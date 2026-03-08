package com.metrowave.app.ui.nowplaying

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.data.model.Song
import com.metrowave.app.databinding.FragmentNowPlayingBinding
import com.metrowave.app.viewmodel.PlayerViewModel
import kotlinx.coroutines.*

class NowPlayingFragment : Fragment() {

    private var _binding: FragmentNowPlayingBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PlayerViewModel
    private val handler = Handler(Looper.getMainLooper())
    private var progressRunnable: Runnable? = null
    private var isDragging = false
    private var lastArtistLoaded = ""

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentNowPlayingBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]
        setupControls()
        setupSeekBar()
        observeViewModel()
        startProgressUpdater()
    }

    private fun setupControls() {
        val act = requireActivity() as MainActivity
        binding.btnPlayPause.setOnClickListener { act.musicService?.togglePlayPause() }
        binding.btnNext.setOnClickListener      { act.musicService?.skipToNext() }
        binding.btnPrevious.setOnClickListener  { act.musicService?.skipToPrevious() }

        binding.btnShuffle.setOnClickListener {
            val svc = act.musicService ?: return@setOnClickListener
            svc.isShuffleOn = !svc.isShuffleOn
            updateShuffleButton(svc.isShuffleOn)
        }
        binding.btnRepeat.setOnClickListener {
            val svc = act.musicService ?: return@setOnClickListener
            svc.repeatMode = when (svc.repeatMode) {
                androidx.media3.common.Player.REPEAT_MODE_OFF ->
                    androidx.media3.common.Player.REPEAT_MODE_ONE
                else -> androidx.media3.common.Player.REPEAT_MODE_OFF
            }
            updateRepeatButton(svc.repeatMode)
        }

        // Sync button states with service
        act.musicService?.let { svc ->
            updateShuffleButton(svc.isShuffleOn)
            updateRepeatButton(svc.repeatMode)
        }
    }

    private fun setupSeekBar() {
        binding.seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, prog: Int, fromUser: Boolean) {
                if (fromUser) {
                    val dur = (requireActivity() as MainActivity)
                        .musicService?.getDuration() ?: 1L
                    binding.tvCurrentTime.text = formatTime((prog / 100.0 * dur).toLong())
                }
            }
            override fun onStartTrackingTouch(sb: SeekBar?) { isDragging = true }
            override fun onStopTrackingTouch(sb: SeekBar?) {
                isDragging = false
                val dur    = (requireActivity() as MainActivity)
                    .musicService?.getDuration() ?: 1L
                val newPos = ((sb?.progress ?: 0) / 100.0 * dur).toLong()
                (requireActivity() as MainActivity).musicService?.seekTo(newPos)
            }
        })
    }

    private fun observeViewModel() {
        viewModel.currentSong.observe(viewLifecycleOwner) { song ->
            if (song != null) updateUI(song) else showEmpty()
        }
        viewModel.isPlaying.observe(viewLifecycleOwner) { playing ->
            binding.btnPlayPause.setImageResource(
                if (playing) R.drawable.ic_pause else R.drawable.ic_play
            )
        }
    }

    private fun updateUI(song: Song) {
        binding.tvSongTitle.text   = song.title
        binding.tvArtistAlbum.text = "${song.artist.uppercase()} · ${song.album.uppercase()}"
        binding.tvTotalTime.text   = song.durationFormatted

        // Album art thumbnail
        Glide.with(this).load(song.albumArtUri)
            .placeholder(R.drawable.ic_album_placeholder)
            .error(R.drawable.ic_album_placeholder)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .centerCrop()
            .into(binding.ivAlbumThumb)

        // Background — only reload if artist changed
        if (song.artist != lastArtistLoaded) {
            lastArtistLoaded = song.artist
            lifecycleScope.launch {
                if (_binding == null) return@launch
                ArtistImageHelper.loadArtistBackground(
                    requireContext(),
                    song.artist,
                    song.albumArtUri,
                    binding.ivArtistBackground,
                    blurRadius = 10,
                    blurSampling = 2
                )
            }
        }
    }

    private fun showEmpty() {
        lastArtistLoaded = ""
        binding.tvSongTitle.text   = getString(R.string.nothing_playing)
        binding.tvArtistAlbum.text = getString(R.string.swipe_to_explore)
        binding.ivArtistBackground.setImageResource(R.drawable.bg_no_artist)
        binding.ivAlbumThumb.setImageResource(R.drawable.ic_album_placeholder)
    }

    private fun startProgressUpdater() {
        progressRunnable = object : Runnable {
            override fun run() {
                if (!isDragging) {
                    val svc = (activity as? MainActivity)?.musicService
                    if (svc != null) {
                        val pos  = svc.getCurrentPosition()
                        val dur  = svc.getDuration()
                        val prog = ((pos.toDouble() / dur) * 100).toInt()
                        binding.seekBar.progress = prog.coerceIn(0, 100)
                        binding.tvCurrentTime.text = formatTime(pos)
                    }
                }
                handler.postDelayed(this, 500)
            }
        }
        handler.post(progressRunnable!!)
    }

    private fun formatTime(ms: Long): String {
        val s = (ms / 1000).coerceAtLeast(0)
        return "%d:%02d".format(s / 60, s % 60)
    }

    private fun updateShuffleButton(active: Boolean) {
        binding.btnShuffle.alpha       = if (active) 1f else 0.4f
        binding.dotShuffle.visibility  = if (active) View.VISIBLE else View.GONE
    }

    private fun updateRepeatButton(mode: Int) {
        val on = mode != androidx.media3.common.Player.REPEAT_MODE_OFF
        binding.btnRepeat.alpha       = if (on) 1f else 0.4f
        binding.dotRepeat.visibility  = if (on) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        progressRunnable?.let { handler.removeCallbacks(it) }
        _binding = null
        super.onDestroyView()
    }
}
