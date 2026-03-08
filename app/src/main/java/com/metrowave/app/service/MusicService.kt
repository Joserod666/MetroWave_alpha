package com.metrowave.app.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.graphics.Bitmap
import android.os.Binder
import android.os.IBinder
import android.support.v4.media.MediaMetadataCompat
import android.support.v4.media.session.MediaSessionCompat
import android.support.v4.media.session.PlaybackStateCompat
import androidx.core.app.NotificationCompat
import androidx.lifecycle.LifecycleService
import androidx.media.app.NotificationCompat.MediaStyle
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.data.local.PreferencesManager
import com.metrowave.app.data.model.Song
import kotlinx.coroutines.*

class MusicService : LifecycleService() {

    companion object {
        const val CHANNEL_ID       = "metrowave_playback"
        const val NOTIFICATION_ID  = 1
        const val ACTION_PLAY_PAUSE = "com.metrowave.PLAY_PAUSE"
        const val ACTION_NEXT       = "com.metrowave.NEXT"
        const val ACTION_PREV       = "com.metrowave.PREV"
        const val ACTION_STOP       = "com.metrowave.STOP"
    }

    private lateinit var player: ExoPlayer
    private lateinit var mediaSession: MediaSessionCompat
    private lateinit var prefs: PreferencesManager
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    val binder = MusicBinder()

    var currentQueue: List<Song> = emptyList()
        private set
    var currentIndex: Int = -1
        private set
    var isShuffleOn: Boolean = false
        set(v) { field = v; prefs.shuffleOn = v }
    var repeatMode: Int = Player.REPEAT_MODE_OFF
        set(v) { field = v; prefs.repeatMode = v }
    private var shuffledIndices: List<Int> = emptyList()

    val audioSessionId: Int get() =
        if (::player.isInitialized) player.audioSessionId else 0

    private val listeners = mutableListOf<PlaybackListener>()

    interface PlaybackListener {
        fun onSongChanged(song: Song?)
        fun onPlayStateChanged(isPlaying: Boolean)
    }

    fun addListener(l: PlaybackListener)    { listeners.add(l) }
    fun removeListener(l: PlaybackListener) { listeners.remove(l) }

    inner class MusicBinder : Binder() {
        fun getService(): MusicService = this@MusicService
    }

    // ── MediaSession callbacks — lockscreen, Bluetooth, HyperOS Island ──
    private val sessionCallback = object : MediaSessionCompat.Callback() {
        override fun onPlay()               { resume() }
        override fun onPause()              { pause() }
        override fun onSkipToNext()         { skipToNext() }
        override fun onSkipToPrevious()     { skipToPrevious() }
        override fun onSeekTo(pos: Long)    { seekTo(pos) }
        override fun onStop()               { pause(); stopForeground(false) }
        override fun onSetShuffleMode(mode: Int) {
            isShuffleOn = mode == PlaybackStateCompat.SHUFFLE_MODE_ALL
        }
        override fun onSetRepeatMode(mode: Int) {
            repeatMode = when (mode) {
                PlaybackStateCompat.REPEAT_MODE_ONE -> Player.REPEAT_MODE_ONE
                else -> Player.REPEAT_MODE_OFF
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        prefs = PreferencesManager(this)
        createNotificationChannel()

        player = ExoPlayer.Builder(this).build()
        player.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                if (state == Player.STATE_ENDED) handleSongEnded()
                updatePlaybackState()
                updateNotification()
                // Save position periodically
                if (state == Player.STATE_READY) saveState()
            }
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                listeners.forEach { it.onPlayStateChanged(isPlaying) }
                updatePlaybackState()
                updateNotification()
            }
        })

        mediaSession = MediaSessionCompat(this, "MetroWave").apply {
            setCallback(sessionCallback)
            setFlags(
                MediaSessionCompat.FLAG_HANDLES_MEDIA_BUTTONS or
                MediaSessionCompat.FLAG_HANDLES_TRANSPORT_CONTROLS
            )
            isActive = true
        }

        // Restore saved state
        isShuffleOn = prefs.shuffleOn
        repeatMode  = prefs.repeatMode
    }

    override fun onBind(intent: Intent): IBinder {
        super.onBind(intent)
        return binder
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        when (intent?.action) {
            ACTION_PLAY_PAUSE -> togglePlayPause()
            ACTION_NEXT       -> skipToNext()
            ACTION_PREV       -> skipToPrevious()
            ACTION_STOP       -> { pause(); stopForeground(false) }
        }
        return START_STICKY
    }

    // ── Queue management ──
    fun setQueue(songs: List<Song>, startIndex: Int = 0) {
        currentQueue    = songs
        currentIndex    = startIndex.coerceIn(0, songs.size - 1)
        shuffledIndices = songs.indices.toList().shuffled()
        playCurrentSong()
        saveState()
    }

    fun restoreQueue(songs: List<Song>, index: Int, position: Long) {
        currentQueue    = songs
        currentIndex    = index.coerceIn(0, songs.size - 1)
        shuffledIndices = songs.indices.toList().shuffled()
        if (currentIndex !in currentQueue.indices) return
        val song = currentQueue[currentIndex]
        player.setMediaItem(MediaItem.fromUri(song.uri))
        player.prepare()
        player.seekTo(position)
        // Don't auto-play on restore — user decides
        listeners.forEach { it.onSongChanged(song) }
        updateMediaSessionMetadata(song, null)
        updatePlaybackState()
        startForeground(NOTIFICATION_ID, buildNotification(null))
    }

    fun playCurrentSong() {
        if (currentIndex !in currentQueue.indices) return
        val song = currentQueue[currentIndex]
        player.setMediaItem(MediaItem.fromUri(song.uri))
        player.prepare()
        player.play()
        listeners.forEach { it.onSongChanged(song) }
        updateMediaSessionMetadata(song, null)
        updatePlaybackState()
        startForeground(NOTIFICATION_ID, buildNotification(null))
        // Load album art async for notification
        loadArtForNotification(song)
    }

    fun togglePlayPause() { if (player.isPlaying) pause() else resume() }
    fun resume()          { player.play() }
    fun pause()           { player.pause(); saveState() }
    fun isPlaying(): Boolean = player.isPlaying

    fun skipToNext() {
        if (currentQueue.isEmpty()) return
        currentIndex = when {
            isShuffleOn -> {
                val pos = shuffledIndices.indexOf(currentIndex)
                shuffledIndices[(pos + 1) % shuffledIndices.size]
            }
            else -> (currentIndex + 1) % currentQueue.size
        }
        playCurrentSong()
    }

    fun skipToPrevious() {
        if (currentQueue.isEmpty()) return
        if (player.currentPosition > 3000) { player.seekTo(0); return }
        currentIndex = when {
            isShuffleOn -> {
                val pos = shuffledIndices.indexOf(currentIndex)
                shuffledIndices[if (pos > 0) pos - 1 else shuffledIndices.size - 1]
            }
            else -> if (currentIndex > 0) currentIndex - 1 else currentQueue.size - 1
        }
        playCurrentSong()
    }

    fun seekTo(posMs: Long)         { player.seekTo(posMs) }
    fun getCurrentPosition(): Long  = player.currentPosition
    fun getDuration(): Long         = player.duration.coerceAtLeast(1L)
    fun getCurrentSong(): Song?     =
        if (currentIndex in currentQueue.indices) currentQueue[currentIndex] else null

    // ── State persistence ──
    private fun saveState() {
        prefs.lastQueueIds    = currentQueue.map { it.id }
        prefs.lastQueueIndex  = currentIndex
        prefs.lastPosition    = player.currentPosition
        getCurrentSong()?.let { prefs.lastSongId = it.id }
    }

    // ── Internal ──
    private fun handleSongEnded() {
        when (repeatMode) {
            Player.REPEAT_MODE_ONE -> playCurrentSong()
            else -> skipToNext()
        }
    }

    private fun updateMediaSessionMetadata(song: Song, art: Bitmap?) {
        val builder = MediaMetadataCompat.Builder()
            .putString(MediaMetadataCompat.METADATA_KEY_TITLE,  song.title)
            .putString(MediaMetadataCompat.METADATA_KEY_ARTIST, song.artist)
            .putString(MediaMetadataCompat.METADATA_KEY_ALBUM,  song.album)
            .putLong(MediaMetadataCompat.METADATA_KEY_DURATION, song.duration)
        if (art != null) builder.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, art)
        mediaSession.setMetadata(builder.build())
    }

    private fun updatePlaybackState() {
        val state = if (player.isPlaying)
            PlaybackStateCompat.STATE_PLAYING else PlaybackStateCompat.STATE_PAUSED
        mediaSession.setPlaybackState(
            PlaybackStateCompat.Builder()
                .setActions(
                    PlaybackStateCompat.ACTION_PLAY or
                    PlaybackStateCompat.ACTION_PAUSE or
                    PlaybackStateCompat.ACTION_PLAY_PAUSE or
                    PlaybackStateCompat.ACTION_SKIP_TO_NEXT or
                    PlaybackStateCompat.ACTION_SKIP_TO_PREVIOUS or
                    PlaybackStateCompat.ACTION_SEEK_TO or
                    PlaybackStateCompat.ACTION_STOP
                )
                .setState(state, player.currentPosition, 1f)
                .build()
        )
    }

    private fun loadArtForNotification(song: Song) {
        scope.launch(Dispatchers.IO) {
            val art: Bitmap? = try {
                if (song.albumArtUri != null)
                    Glide.with(this@MusicService).asBitmap()
                        .load(song.albumArtUri).submit(256, 256).get()
                else null
            } catch (e: Exception) { null }
            withContext(Dispatchers.Main) {
                if (art != null) updateMediaSessionMetadata(song, art)
                (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
                    .notify(NOTIFICATION_ID, buildNotification(art))
            }
        }
    }

    private fun updateNotification() {
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
            .notify(NOTIFICATION_ID, buildNotification(null))
    }

    private fun buildNotification(art: Bitmap?): Notification {
        val song = getCurrentSong()
        fun svcPi(action: String, code: Int) = PendingIntent.getService(
            this, code,
            Intent(this, MusicService::class.java).apply { this.action = action },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val mainPi = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val playIcon  = if (player.isPlaying) R.drawable.ic_pause else R.drawable.ic_play
        val playLabel = if (player.isPlaying) "Pause" else "Play"

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle(song?.title ?: "MetroWave")
            .setContentText("${song?.artist ?: ""} — ${song?.album ?: ""}")
            .setSmallIcon(R.drawable.ic_music_note)
            .setLargeIcon(art)
            .setContentIntent(mainPi)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(player.isPlaying)
            .setShowWhen(false)
            .addAction(R.drawable.ic_skip_previous, "Prev",  svcPi(ACTION_PREV, 1))
            .addAction(playIcon, playLabel,                   svcPi(ACTION_PLAY_PAUSE, 2))
            .addAction(R.drawable.ic_skip_next,     "Next",  svcPi(ACTION_NEXT, 3))
            .setStyle(
                MediaStyle()
                    .setMediaSession(mediaSession.sessionToken)
                    .setShowActionsInCompactView(0, 1, 2)
            )
            .build()
    }

    private fun createNotificationChannel() {
        val ch = NotificationChannel(CHANNEL_ID, "MetroWave Playback",
            NotificationManager.IMPORTANCE_LOW).apply {
            setShowBadge(false)
            description = "Music playback controls"
        }
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
            .createNotificationChannel(ch)
    }

    override fun onDestroy() {
        saveState()
        scope.cancel()
        mediaSession.release()
        player.release()
        super.onDestroy()
    }
}
