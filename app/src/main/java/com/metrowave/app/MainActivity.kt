package com.metrowave.app

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.google.android.gms.cast.framework.CastButtonFactory
import com.google.android.gms.cast.framework.CastContext
import com.metrowave.app.cast.CastManager
import com.metrowave.app.databinding.ActivityMainBinding
import com.metrowave.app.service.MusicService
import com.metrowave.app.ui.library.LibraryPagerAdapter
import com.metrowave.app.viewmodel.PlayerViewModel
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), MusicService.PlaybackListener {

    lateinit var binding: ActivityMainBinding
    lateinit var viewModel: PlayerViewModel
    var musicService: MusicService? = null
    private var isBound = false
    private val handler = Handler(Looper.getMainLooper())
    private var miniProgressRunnable: Runnable? = null

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, iBinder: IBinder?) {
            val svc = (iBinder as MusicService.MusicBinder).getService()
            musicService = svc
            svc.addListener(this@MainActivity)
            isBound = true

            // Handle pending restore
            pendingRestore?.let { restore ->
                pendingRestore = null
                performRestore(svc, restore)
            }

            // Show current song if already playing
            svc.getCurrentSong()?.let {
                viewModel.currentSong.value = it
                viewModel.isPlaying.value   = svc.isPlaying()
            }
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            isBound = false
            musicService = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Init Chromecast
        try { CastManager.init(this) } catch (e: Exception) { /* Not available */ }

        viewModel = ViewModelProvider(this)[PlayerViewModel::class.java]
        viewModel.loadLibrary()

        setupViewPager()
        setupMiniPlayer()
        observeViewModel()
        bindMusicService()

        // Fragment overlay visibility  
        supportFragmentManager.addOnBackStackChangedListener {
            val hasBack = supportFragmentManager.backStackEntryCount > 0
            binding.fragmentContainer.visibility = if (hasBack) View.VISIBLE else View.GONE
        }
    }

    private fun setupViewPager() {
        binding.viewPager.adapter = LibraryPagerAdapter(this)
        binding.viewPager.offscreenPageLimit = 5
        binding.viewPager.setCurrentItem(0, false)
        // Hide mini player on Now Playing
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                val hasSong = viewModel.currentSong.value != null
                binding.miniPlayerContainer.visibility =
                    if (position == 0 || !hasSong) View.GONE else View.VISIBLE
            }
        })
    }

    private fun setupMiniPlayer() {
        binding.miniPlayerContainer.setOnClickListener {
            binding.viewPager.setCurrentItem(0, true)
        }
        binding.miniBtnPlayPause.setOnClickListener { musicService?.togglePlayPause() }
        binding.miniBtnNext.setOnClickListener      { musicService?.skipToNext() }
        binding.miniBtnPrev.setOnClickListener      { musicService?.skipToPrevious() }

        // Animate mini player progress bar
        miniProgressRunnable = object : Runnable {
            override fun run() {
                val svc = musicService
                if (svc != null) {
                    val pos = svc.getCurrentPosition()
                    val dur = svc.getDuration()
                    if (dur > 0) {
                        binding.miniProgress.scaleX = (pos.toFloat() / dur.toFloat()).coerceIn(0f, 1f)
                    }
                }
                handler.postDelayed(this, 500)
            }
        }
        handler.post(miniProgressRunnable!!)
    }

    private fun observeViewModel() {
        viewModel.currentSong.observe(this) { song ->
            if (song == null) {
                binding.miniPlayerContainer.visibility = View.GONE
                return@observe
            }
            // Update mini player
            binding.miniTitle.text  = song.title
            binding.miniArtist.text = song.artist
            Glide.with(this)
                .load(song.albumArtUri)
                .placeholder(R.drawable.ic_album_placeholder)
                .error(R.drawable.ic_album_placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .into(binding.miniAlbumArt)
            // Show mini player if not on page 0
            if (binding.viewPager.currentItem != 0) {
                binding.miniPlayerContainer.visibility = View.VISIBLE
            }
            lifecycleScope.launch {
                com.metrowave.app.ui.nowplaying.ArtistImageHelper.loadArtistBackground(
                    this@MainActivity,
                    song.artist,
                    song.albumArtUri,
                    binding.ivGlobalBackground,
                    blurRadius = 12,
                    blurSampling = 3
                )
            }
        }

        viewModel.isPlaying.observe(this) { playing ->
            binding.miniBtnPlayPause.setImageResource(
                if (playing) R.drawable.ic_pause else R.drawable.ic_play
            )
        }

        // Restore last queue after library loads
        viewModel.restoreState.observe(this) { restore ->
            restore ?: return@observe
            viewModel.restoreState.value = null // consume
            val svc = musicService ?: run {
                // Service not bound yet — queue the restore for when it connects
                pendingRestore = restore
                return@observe
            }
            performRestore(svc, restore)
        }
    }

    private var pendingRestore: PlayerViewModel.RestoreState? = null

    private fun performRestore(svc: MusicService, restore: PlayerViewModel.RestoreState) {
        svc.restoreQueue(restore.queue, restore.index, restore.position)
    }

    private fun bindMusicService() {
        val intent = Intent(this, MusicService::class.java)
        startService(intent)
        bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
    }

    override fun onBackPressed() {
        if (supportFragmentManager.backStackEntryCount > 0) {
            supportFragmentManager.popBackStack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onSongChanged(song: com.metrowave.app.data.model.Song?) {
        runOnUiThread { viewModel.currentSong.value = song }
    }
    override fun onPlayStateChanged(isPlaying: Boolean) {
        runOnUiThread { viewModel.isPlaying.value = isPlaying }
    }

    override fun onDestroy() {
        miniProgressRunnable?.let { handler.removeCallbacks(it) }
        if (isBound) {
            musicService?.removeListener(this)
            unbindService(serviceConnection)
        }
        super.onDestroy()
    }
}
