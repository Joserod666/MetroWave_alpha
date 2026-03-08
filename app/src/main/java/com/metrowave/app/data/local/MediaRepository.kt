package com.metrowave.app.data.local

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import com.metrowave.app.data.model.Album
import com.metrowave.app.data.model.Artist
import com.metrowave.app.data.model.Song

class MediaRepository(private val context: Context) {

    fun getAllSongs(): List<Song> {
        val songs = mutableListOf<Song>()
        val uri   = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        val proj  = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST,
            MediaStore.Audio.Media.ALBUM,
            MediaStore.Audio.Media.ALBUM_ID,
            MediaStore.Audio.Media.DURATION
        )
        val sel   = "${MediaStore.Audio.Media.IS_MUSIC} != 0 AND ${MediaStore.Audio.Media.DURATION} > 30000"
        val sort  = "${MediaStore.Audio.Media.TITLE} ASC"
        context.contentResolver.query(uri, proj, sel, null, sort)?.use { c ->
            val idCol      = c.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val titleCol   = c.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val artistCol  = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
            val albumCol   = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM)
            val albumIdCol = c.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM_ID)
            val durCol     = c.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)
            while (c.moveToNext()) {
                val id       = c.getLong(idCol)
                val albumId  = c.getLong(albumIdCol)
                val artUri   = Uri.parse("content://media/external/audio/albumart/$albumId")
                songs.add(Song(
                    id          = id,
                    title       = c.getString(titleCol) ?: "Unknown",
                    artist      = c.getString(artistCol) ?: "Unknown Artist",
                    album       = c.getString(albumCol)  ?: "Unknown Album",
                    albumId     = albumId,
                    uri         = ContentUris.withAppendedId(uri, id),
                    albumArtUri = artUri,
                    duration    = c.getLong(durCol)
                ))
            }
        }
        return songs
    }

    fun getAllAlbums(): List<Album> {
        val albums = mutableListOf<Album>()
        val uri    = MediaStore.Audio.Albums.EXTERNAL_CONTENT_URI
        val proj   = arrayOf(
            MediaStore.Audio.Albums._ID,
            MediaStore.Audio.Albums.ALBUM,
            MediaStore.Audio.Albums.ARTIST,
            MediaStore.Audio.Albums.NUMBER_OF_SONGS
        )
        context.contentResolver.query(uri, proj, null, null,
            "${MediaStore.Audio.Albums.ALBUM} ASC")?.use { c ->
            val idCol    = c.getColumnIndexOrThrow(MediaStore.Audio.Albums._ID)
            val titleCol = c.getColumnIndexOrThrow(MediaStore.Audio.Albums.ALBUM)
            val artCol   = c.getColumnIndexOrThrow(MediaStore.Audio.Albums.ARTIST)
            val cntCol   = c.getColumnIndexOrThrow(MediaStore.Audio.Albums.NUMBER_OF_SONGS)
            while (c.moveToNext()) {
                val id     = c.getLong(idCol)
                val artUri = Uri.parse("content://media/external/audio/albumart/$id")
                albums.add(Album(
                    id          = id,
                    title       = c.getString(titleCol) ?: "Unknown Album",
                    artist      = c.getString(artCol)   ?: "Unknown Artist",
                    songCount   = c.getInt(cntCol),
                    albumArtUri = artUri
                ))
            }
        }
        return albums
    }

    fun getAllArtists(): List<Artist> {
        val map  = mutableMapOf<String, Int>()
        getAllSongs().forEach { map[it.artist] = (map[it.artist] ?: 0) + 1 }
        return map.entries
            .sortedBy { it.key }
            .map { Artist(it.key, it.value) }
    }

    fun getSongsByArtist(name: String): List<Song> =
        getAllSongs().filter { it.artist.equals(name, ignoreCase = true) }

    fun getSongsByAlbum(albumId: Long): List<Song> =
        getAllSongs().filter { it.albumId == albumId }
}
