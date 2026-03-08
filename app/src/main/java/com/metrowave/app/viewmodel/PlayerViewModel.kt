package com.metrowave.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.metrowave.app.data.local.MediaRepository
import com.metrowave.app.data.local.PreferencesManager
import com.metrowave.app.data.model.Album
import com.metrowave.app.data.model.Artist
import com.metrowave.app.data.model.Song
import kotlinx.coroutines.*

class PlayerViewModel(app: Application) : AndroidViewModel(app) {

    val allSongs    = MutableLiveData<List<Song>>(emptyList())
    val allAlbums   = MutableLiveData<List<Album>>(emptyList())
    val allArtists  = MutableLiveData<List<Artist>>(emptyList())
    val currentSong = MutableLiveData<Song?>()
    val isPlaying   = MutableLiveData(false)

    // Restore data
    data class RestoreState(val queue: List<Song>, val index: Int, val position: Long)
    val restoreState = MutableLiveData<RestoreState?>()

    private val repo  = MediaRepository(app)
    val prefs         = PreferencesManager(app)
    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    fun loadLibrary() {
        scope.launch {
            val songs   = withContext(Dispatchers.IO) { repo.getAllSongs() }
            val albums  = withContext(Dispatchers.IO) { repo.getAllAlbums() }
            val artists = withContext(Dispatchers.IO) { repo.getAllArtists() }
            allSongs.value   = songs
            allAlbums.value  = albums
            allArtists.value = artists

            // Attempt to restore last queue
            val savedIds  = prefs.lastQueueIds
            val savedIdx  = prefs.lastQueueIndex
            val savedPos  = prefs.lastPosition
            if (savedIds.isNotEmpty()) {
                val songMap = songs.associateBy { it.id }
                val queue   = savedIds.mapNotNull { songMap[it] }
                if (queue.isNotEmpty()) {
                    restoreState.value = RestoreState(queue, savedIdx, savedPos)
                }
            }
        }
    }

    suspend fun getSongsByArtist(name: String): List<Song> =
        withContext(Dispatchers.IO) { repo.getSongsByArtist(name) }

    suspend fun getSongsByAlbum(id: Long): List<Song> =
        withContext(Dispatchers.IO) { repo.getSongsByAlbum(id) }

    override fun onCleared() { scope.cancel(); super.onCleared() }
}
