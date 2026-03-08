package com.metrowave.app.ui.artist

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.databinding.FragmentArtistDetailBinding
import com.metrowave.app.ui.library.SongsAdapter
import com.metrowave.app.ui.nowplaying.ArtistImageHelper
import com.metrowave.app.viewmodel.PlayerViewModel
import kotlinx.coroutines.launch

class ArtistDetailFragment : Fragment() {
    private var _binding: FragmentArtistDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PlayerViewModel

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentArtistDetailBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]
        val artistName = arguments?.getString("artistName") ?: return

        binding.tvArtistName.text = artistName
        binding.btnBack.setOnClickListener { requireActivity().onBackPressed() }

        val adapter = SongsAdapter { song, allSongs ->
            val act = requireActivity() as MainActivity
            // Only this artist's songs in queue
            act.musicService?.setQueue(allSongs, allSongs.indexOf(song))
            act.binding.viewPager.setCurrentItem(0, true)
        }
        binding.recyclerSongs.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerSongs.adapter = adapter

        lifecycleScope.launch {
            val songs = viewModel.getSongsByArtist(artistName)
            adapter.submitList(songs)
            binding.tvSongCount.text = "${songs.size} songs"

            // Background: Last.fm → MusicBrainz → local art
            val firstArt = songs.firstOrNull { it.albumArtUri != null }?.albumArtUri
            ArtistImageHelper.loadArtistBackground(
                requireContext(), artistName, firstArt,
                binding.ivArtistBackground, blurRadius = 10, blurSampling = 2
            )
        }

        binding.btnPlayAll.setOnClickListener {
            lifecycleScope.launch {
                val songs = viewModel.getSongsByArtist(artistName)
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
