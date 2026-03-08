package com.metrowave.app.ui.artist

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.databinding.FragmentArtistsBinding
import com.metrowave.app.viewmodel.PlayerViewModel

class ArtistsFragment : Fragment() {
    private var _binding: FragmentArtistsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentArtistsBinding.inflate(i, c, false); return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]
        val adapter = ArtistsAdapter { artist ->
            val frag = ArtistDetailFragment().apply {
                arguments = Bundle().apply { putString("artistName", artist.name) }
            }
            val act = requireActivity() as MainActivity
            act.binding.fragmentContainer.visibility = View.VISIBLE
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, frag)
                .addToBackStack(null).commit()
        }
        binding.recyclerArtists.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerArtists.adapter = adapter

        viewModel.allArtists.observe(viewLifecycleOwner) { artists ->
            adapter.submitList(artists)
            binding.azBar.setLetters(
                artists.map { it.name.first().uppercaseChar() }.distinct().sorted()
            )
        }
        binding.azBar.setOnLetterSelectedListener { letter ->
            val list = viewModel.allArtists.value ?: return@setOnLetterSelectedListener
            val idx = list.indexOfFirst { it.name.startsWith(letter, ignoreCase = true) }
            if (idx >= 0) binding.recyclerArtists.scrollToPosition(idx)
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
