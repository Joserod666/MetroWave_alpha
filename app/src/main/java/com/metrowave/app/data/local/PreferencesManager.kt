package com.metrowave.app.data.local

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("metrowave_state", Context.MODE_PRIVATE)

    var lastSongId: Long
        get() = prefs.getLong("last_song_id", -1L)
        set(v) = prefs.edit().putLong("last_song_id", v).apply()

    var lastPosition: Long
        get() = prefs.getLong("last_position", 0L)
        set(v) = prefs.edit().putLong("last_position", v).apply()

    var lastQueueIds: List<Long>
        get() {
            val str = prefs.getString("last_queue", "") ?: ""
            return if (str.isEmpty()) emptyList()
            else str.split(",").mapNotNull { it.toLongOrNull() }
        }
        set(ids) = prefs.edit()
            .putString("last_queue", ids.joinToString(",")).apply()

    var lastQueueIndex: Int
        get() = prefs.getInt("last_queue_index", 0)
        set(v) = prefs.edit().putInt("last_queue_index", v).apply()

    var shuffleOn: Boolean
        get() = prefs.getBoolean("shuffle", false)
        set(v) = prefs.edit().putBoolean("shuffle", v).apply()

    var repeatMode: Int
        get() = prefs.getInt("repeat", 0)
        set(v) = prefs.edit().putInt("repeat", v).apply()

    // Last.fm
    var lastFmSessionKey: String
        get() = prefs.getString("lastfm_session", "") ?: ""
        set(v) = prefs.edit().putString("lastfm_session", v).apply()

    var lastFmUsername: String
        get() = prefs.getString("lastfm_user", "") ?: ""
        set(v) = prefs.edit().putString("lastfm_user", v).apply()
}
