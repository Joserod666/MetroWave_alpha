package com.metrowave.app.data.remote

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * MusicBrainz + Cover Art Archive — free, no API key needed.
 * Used as fallback when Last.fm has no artist image.
 */
object MusicBrainzApi {

    private const val MB_BASE = "https://musicbrainz.org/ws/2"
    private const val CAA_BASE = "https://coverartarchive.org/release"

    /**
     * Search MusicBrainz for an artist MBID, then get their image
     * from the Cover Art Archive via a release lookup.
     */
    fun getArtistImageUrl(artistName: String): String? {
        return try {
            // 1. Find MBID for artist
            val encoded = URLEncoder.encode(artistName, "UTF-8")
            val searchUrl = "$MB_BASE/artist/?query=artist:$encoded&fmt=json&limit=1"
            val conn1 = (URL(searchUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 6000; readTimeout = 6000
                setRequestProperty("User-Agent", "MetroWave/2.0 (android)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn1.responseCode != 200) return null
            val json1 = conn1.inputStream.bufferedReader().readText()
            conn1.disconnect()

            val artists = JSONObject(json1).getJSONArray("artists")
            if (artists.length() == 0) return null
            val mbid = artists.getJSONObject(0).getString("id")

            // 2. Get a release for this artist
            val relUrl = "$MB_BASE/release/?artist=$mbid&fmt=json&limit=5"
            val conn2 = (URL(relUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 6000; readTimeout = 6000
                setRequestProperty("User-Agent", "MetroWave/2.0 (android)")
                setRequestProperty("Accept", "application/json")
            }
            if (conn2.responseCode != 200) return null
            val json2 = conn2.inputStream.bufferedReader().readText()
            conn2.disconnect()

            val releases = JSONObject(json2).getJSONArray("releases")
            if (releases.length() == 0) return null

            // 3. Try Cover Art Archive for each release
            for (i in 0 until releases.length().coerceAtMost(3)) {
                val releaseId = releases.getJSONObject(i).getString("id")
                val artUrl = "$CAA_BASE/$releaseId/front-500"
                val conn3 = (URL(artUrl).openConnection() as HttpURLConnection).apply {
                    connectTimeout = 4000; readTimeout = 4000
                    instanceFollowRedirects = true
                    setRequestProperty("User-Agent", "MetroWave/2.0 (android)")
                }
                if (conn3.responseCode == 200) {
                    conn3.disconnect()
                    return artUrl
                }
                conn3.disconnect()
            }
            null
        } catch (e: Exception) { null }
    }
}
