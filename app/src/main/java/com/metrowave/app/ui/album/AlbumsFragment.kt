package com.metrowave.app.ui.album

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.databinding.FragmentAlbumsBinding
import com.metrowave.app.viewmodel.PlayerViewModel

class AlbumsFragment : Fragment() {
    private var _binding: FragmentAlbumsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentAlbumsBinding.inflate(i, c, false); return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]
        val adapter = AlbumsAdapter { album ->
            val frag = AlbumDetailFragment().apply {
                arguments = Bundle().apply {
                    putLong("albumId", album.id)
                    putString("albumTitle", album.title)
                    putString("albumArtist", album.artist)
                }
            }
            val act = requireActivity() as MainActivity
            act.binding.fragmentContainer.visibility = View.VISIBLE
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, frag)
                .addToBackStack(null).commit()
        }
        binding.recyclerAlbums.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerAlbums.adapter = adapter

        viewModel.allAlbums.observe(viewLifecycleOwner) { albums ->
            adapter.submitList(albums)
            binding.azBar.setLetters(
                albums.map { it.title.first().uppercaseChar() }.distinct().sorted()
            )
        }
        binding.azBar.setOnLetterSelectedListener { letter ->
            val list = viewModel.allAlbums.value ?: return@setOnLetterSelectedListener
            val idx = list.indexOfFirst { it.title.startsWith(letter, ignoreCase = true) }
            if (idx >= 0) binding.recyclerAlbums.scrollToPosition(idx)
        }
    }
    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
