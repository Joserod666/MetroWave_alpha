package com.metrowave.app.ui.album

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.databinding.FragmentAlbumDetailBinding
import com.metrowave.app.ui.library.SongsAdapter
import com.metrowave.app.ui.nowplaying.ArtistImageHelper
import com.metrowave.app.viewmodel.PlayerViewModel
import jp.wasabeef.glide.transformations.BlurTransformation
import kotlinx.coroutines.launch

class AlbumDetailFragment : Fragment() {
    private var _binding: FragmentAlbumDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PlayerViewModel

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentAlbumDetailBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]

        val albumId     = arguments?.getLong("albumId") ?: return
        val albumTitle  = arguments?.getString("albumTitle") ?: ""
        val albumArtist = arguments?.getString("albumArtist") ?: ""

        binding.tvAlbumTitle.text  = albumTitle
        binding.tvAlbumArtist.text = albumArtist
        binding.btnBack.setOnClickListener { requireActivity().onBackPressed() }

        val adapter = SongsAdapter { song, allSongs ->
            val act = requireActivity() as MainActivity
            // Only this album's songs in queue
            act.musicService?.setQueue(allSongs, allSongs.indexOf(song))
            act.binding.viewPager.setCurrentItem(0, true)
        }
        binding.recyclerSongs.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerSongs.adapter = adapter

        lifecycleScope.launch {
            val songs = viewModel.getSongsByAlbum(albumId)
            adapter.submitList(songs)
            binding.tvSongCount.text = "${songs.size} songs"

            val artUri = songs.firstOrNull { it.albumArtUri != null }?.albumArtUri
            // Album cover (sharp)
            if (artUri != null) {
                Glide.with(this@AlbumDetailFragment).load(artUri)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .into(binding.ivAlbumCover)
                // Background blurred
                Glide.with(this@AlbumDetailFragment).load(artUri)
                    .transform(BlurTransformation(14, 3))
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(binding.ivAlbumBackground)
            }
        }

        binding.btnPlayAll.setOnClickListener {
            lifecycleScope.launch {
                val songs = viewModel.getSongsByAlbum(albumId)
                if (songs.isNotEmpty()) {
                    (requireActivity() as MainActivity).apply {
                        musicService?.setQueue(songs, 0)
                        binding.viewPager.setCurrentItem(0, true)
                    }
                }
            }
        }
    }

    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
