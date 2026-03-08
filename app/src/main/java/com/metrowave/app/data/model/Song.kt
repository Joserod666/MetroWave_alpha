package com.metrowave.app.data.model

import android.net.Uri

data class Song(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val albumId: Long,
    val uri: Uri,
    val albumArtUri: Uri?,
    val duration: Long
) {
    val durationFormatted: String get() {
        val s = (duration / 1000).coerceAtLeast(0)
        return "%d:%02d".format(s / 60, s % 60)
    }
}
