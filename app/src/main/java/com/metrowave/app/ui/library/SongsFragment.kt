package com.metrowave.app.ui.library

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.metrowave.app.MainActivity
import com.metrowave.app.databinding.FragmentSongsBinding
import com.metrowave.app.viewmodel.PlayerViewModel

class SongsFragment : Fragment() {
    private var _binding: FragmentSongsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentSongsBinding.inflate(i, c, false); return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]
        val adapter = SongsAdapter { song, allSongs ->
            val act = requireActivity() as MainActivity
            act.musicService?.setQueue(allSongs, allSongs.indexOf(song))
            act.binding.viewPager.setCurrentItem(0, true)
        }
        binding.recyclerSongs.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerSongs.adapter = adapter

        viewModel.allSongs.observe(viewLifecycleOwner) { songs ->
            adapter.submitList(songs)
            if (songs.isNotEmpty())
                binding.azBar.setLetters(
                    songs.map { it.title.first().uppercaseChar() }.distinct().sorted()
                )
        }
        binding.azBar.setOnLetterSelectedListener { letter ->
            val list = viewModel.allSongs.value ?: return@setOnLetterSelectedListener
            val idx = list.indexOfFirst { it.title.startsWith(letter, ignoreCase = true) }
            if (idx >= 0) binding.recyclerSongs.scrollToPosition(idx)
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
