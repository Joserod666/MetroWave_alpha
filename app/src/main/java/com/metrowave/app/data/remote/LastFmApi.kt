package com.metrowave.app.data.remote

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object LastFmApi {

    private const val API_KEY    = "7e9458bacfc60e10335797fd680e57ea"
    private const val API_SECRET = "21e26b5aed580d35985837a3d1c284bf"
    private const val BASE       = "https://ws.audioscrobbler.com/2.0/"

    data class UserInfo(val scrobbles: Long, val artistCount: Long, val registered: Long)
    data class RecentTrack(val title: String, val artist: String, val album: String,
                           val albumArtUrl: String?, val isNowPlaying: Boolean)

    // ── Artist image — MusicBrainz MBID → fanart.tv → Deezer ──
    fun getArtistImageUrl(artistName: String): String? {
        return getMusicBrainzArtistImage(artistName)
            ?: getDeezerArtistImage(artistName)
    }

    private fun getMusicBrainzArtistImage(artistName: String): String? {
        return try {
            // Paso 1: obtener MBID del artista
            val conn1 = (URL("https://musicbrainz.org/ws/2/artist/?query=artist:${enc(artistName)}&fmt=json&limit=1")
                .openConnection() as HttpURLConnection).apply {
                connectTimeout = 6000; readTimeout = 8000
                setRequestProperty("User-Agent", "MetroWave/3.0 (android)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn1.responseCode != 200) { conn1.disconnect(); return null }
            val json1 = conn1.inputStream.bufferedReader().readText()
            conn1.disconnect()

            val mbid = JSONObject(json1)
                .optJSONArray("artists")
                ?.optJSONObject(0)
                ?.optString("id", "") ?: ""
            if (mbid.isEmpty()) return null

            // Paso 2: pedir foto del artista a fanart.tv usando el MBID
            val conn2 = (URL("https://webservice.fanart.tv/v3/music/$mbid?api_key=efa4b6d5f8a84a2889f4b0e892e0bc54")
                .openConnection() as HttpURLConnection).apply {
                connectTimeout = 6000; readTimeout = 8000
                setRequestProperty("User-Agent", "MetroWave/3.0 (android)")
            }
            if (conn2.responseCode != 200) { conn2.disconnect(); return null }
            val json2 = conn2.inputStream.bufferedReader().readText()
            conn2.disconnect()

            val obj = JSONObject(json2)
            // artistbackground = foto panorámica ideal para fondo
            // artistthumb = foto cuadrada, segundo intento
            obj.optJSONArray("artistbackground")?.optJSONObject(0)?.optString("url")
                ?: obj.optJSONArray("artistthumb")?.optJSONObject(0)?.optString("url")
        } catch (e: Exception) { null }
    }

    private fun getDeezerArtistImage(artistName: String): String? {
        return try {
            val json = get("https://api.deezer.com/search/artist?q=${enc(artistName)}&limit=1") ?: return null
            val data = JSONObject(json).optJSONArray("data") ?: return null
            if (data.length() == 0) return null
            val picUrl = data.getJSONObject(0).optString("picture_xl", "")
            if (picUrl.isBlank() || picUrl.contains("unknown")) null else picUrl
        } catch (e: Exception) { null }
    }

    // ── Auth ──
    fun getMobileSession(username: String, password: String): String? {
        return try {
            val params = sortedMapOf(
                "api_key"  to API_KEY,
                "method"   to "auth.getMobileSession",
                "password" to password,
                "username" to username
            )
            val sigString = params.entries.joinToString("") { it.key + it.value } + API_SECRET
            val apiSig = md5(sigString)
            val body = params.entries.joinToString("&") { "${enc(it.key)}=${enc(it.value)}" } +
                    "&api_sig=$apiSig&format=json"
            val json = postReadError(BASE, body) ?: return null
            android.util.Log.d("LastFmDebug", "LastFm raw response: $json")
            val obj  = JSONObject(json)
            if (obj.has("error")) {
                android.util.Log.e("LastFm", "Auth error: $json")
                return null
            }
            obj.optJSONObject("session")?.optString("key")
        } catch (e: Exception) {
            android.util.Log.e("LastFm", "Auth exception: ${e.message}")
            null
        }
    }

    // ── Scrobble ──
    fun scrobble(artist: String, track: String, album: String, sessionKey: String): Boolean {
        return try {
            val ts = System.currentTimeMillis() / 1000
            val params = sortedMapOf(
                "album"     to album,
                "api_key"   to API_KEY,
                "artist"    to artist,
                "method"    to "track.scrobble",
                "sk"        to sessionKey,
                "timestamp" to ts.toString(),
                "track"     to track
            )
            val sig  = sig(params)
            val body = params.entries.joinToString("&") { "${enc(it.key)}=${enc(it.value)}" } +
                    "&api_sig=$sig&format=json"
            val resp = postReadError(BASE, body)
            resp != null && !resp.contains("\"error\"")
        } catch (e: Exception) { false }
    }

    // ── Now Playing ──
    fun updateNowPlaying(artist: String, track: String, album: String, sessionKey: String) {
        try {
            val params = sortedMapOf(
                "album"   to album,
                "api_key" to API_KEY,
                "artist"  to artist,
                "method"  to "track.updateNowPlaying",
                "sk"      to sessionKey,
                "track"   to track
            )
            val sig  = sig(params)
            val body = params.entries.joinToString("&") { "${enc(it.key)}=${enc(it.value)}" } +
                    "&api_sig=$sig&format=json"
            post(BASE, body)
        } catch (e: Exception) { }
    }

    // ── User info ──
    fun getUserInfo(username: String): UserInfo? {
        return try {
            val json = get("$BASE?method=user.getinfo&user=${enc(username)}&api_key=$API_KEY&format=json")
                ?: return null
            val user = JSONObject(json).optJSONObject("user") ?: return null
            UserInfo(
                scrobbles   = user.optString("playcount", "0").toLongOrNull() ?: 0,
                artistCount = user.optString("artist_count", "0").toLongOrNull() ?: 0,
                registered  = user.optJSONObject("registered")?.optLong("#text") ?: 0
            )
        } catch (e: Exception) { null }
    }

    // ── Recent tracks ──
    fun getRecentTracks(username: String, limit: Int = 20): List<RecentTrack> {
        return try {
            val json = get("$BASE?method=user.getrecenttracks&user=${enc(username)}" +
                    "&api_key=$API_KEY&format=json&limit=$limit") ?: return emptyList()
            val arr  = JSONObject(json).optJSONObject("recenttracks")
                ?.optJSONArray("track") ?: return emptyList()
            (0 until arr.length()).mapNotNull { i ->
                val t = arr.optJSONObject(i) ?: return@mapNotNull null
                val nowPlaying = t.optJSONObject("@attr")?.optString("nowplaying") == "true"
                val images = t.optJSONArray("image")
                var artUrl: String? = null
                if (images != null) {
                    for (j in images.length() - 1 downTo 0) {
                        val u = images.optJSONObject(j)?.optString("#text", "") ?: ""
                        if (u.isNotBlank() && !u.contains("2a96cbd8")) { artUrl = u; break }
                    }
                }
                RecentTrack(
                    title        = t.optString("name", ""),
                    artist       = t.optJSONObject("artist")?.optString("#text", "") ?: "",
                    album        = t.optJSONObject("album")?.optString("#text", "") ?: "",
                    albumArtUrl  = artUrl,
                    isNowPlaying = nowPlaying
                )
            }
        } catch (e: Exception) { emptyList() }
    }

    // ── HTTP ──
    private fun get(url: String): String? {
        val conn = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 6000; readTimeout = 8000; requestMethod = "GET"
            setRequestProperty("User-Agent", "MetroWave/3.0 (android)")
        }
        return try {
            if (conn.responseCode == 200) conn.inputStream.bufferedReader().readText() else null
        } catch (e: Exception) { null }
        finally { conn.disconnect() }
    }

    private fun post(url: String, body: String): String? {
        val conn = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 6000; readTimeout = 8000
            requestMethod = "POST"; doOutput = true
            setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        }
        return try {
            conn.outputStream.write(body.toByteArray())
            if (conn.responseCode == 200) conn.inputStream.bufferedReader().readText() else null
        } catch (e: Exception) { null }
        finally { conn.disconnect() }
    }

    private fun postReadError(url: String, body: String): String? {
        val conn = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 6000; readTimeout = 8000
            requestMethod = "POST"; doOutput = true
            setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        }
        return try {
            conn.outputStream.write(body.toByteArray())
            val stream = try { conn.inputStream } catch (e: Exception) { conn.errorStream }
            stream?.bufferedReader()?.readText()
        } catch (e: Exception) { null }
        finally { conn.disconnect() }
    }

    private fun enc(s: String): String = URLEncoder.encode(s, "UTF-8")

    private fun sig(params: Map<String, String>): String {
        val raw = params.entries.sortedBy { it.key }
            .joinToString("") { it.key + it.value } + API_SECRET
        return md5(raw)
    }

    private fun md5(s: String): String {
        val bytes = java.security.MessageDigest.getInstance("MD5").digest(s.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
