package com.metrowave.app.ui.lastfm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.metrowave.app.data.remote.LastFmApi
import com.metrowave.app.databinding.FragmentLastfmBinding
import com.metrowave.app.ui.lastfm.ScrobbleAdapter
import com.metrowave.app.viewmodel.PlayerViewModel
import kotlinx.coroutines.*

class LastFmFragment : Fragment() {

    private var _binding: FragmentLastfmBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PlayerViewModel
    private lateinit var adapter: ScrobbleAdapter

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentLastfmBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(requireActivity())[PlayerViewModel::class.java]

        adapter = ScrobbleAdapter()
        binding.recyclerScrobbles.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerScrobbles.adapter = adapter

        val prefs = viewModel.prefs
        if (prefs.lastFmSessionKey.isNotEmpty() && prefs.lastFmUsername.isNotEmpty()) {
            showConnected(prefs.lastFmUsername)
            loadStats(prefs.lastFmUsername)
        } else {
            showLoginForm()
        }

        binding.btnLogin.setOnClickListener {
            val user = binding.etUsername.text?.toString()?.trim() ?: ""
            val pass = binding.etPassword.text?.toString()?.trim() ?: ""
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(requireContext(), "Enter username and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.btnLogin.isEnabled = false
            binding.tvStatus.text = "Connecting…"

            lifecycleScope.launch {
                val key = withContext(Dispatchers.IO) {
                    LastFmApi.getMobileSession(user, pass)
                }
                android.util.Log.d("LastFmDebug", "Login result key=$key")
                if (key != null) {
                    prefs.lastFmSessionKey = key
                    prefs.lastFmUsername   = user
                    showConnected(user)
                    loadStats(user)
                } else {
                    binding.btnLogin.isEnabled = true
                    binding.tvStatus.text = "Login failed. Check credentials."
                }
            }
        }

        binding.btnLogout.setOnClickListener {
            prefs.lastFmSessionKey = ""
            prefs.lastFmUsername   = ""
            showLoginForm()
            adapter.submitList(emptyList())
            binding.tvScrobbles.text = "–"
            binding.tvArtistsCount.text = "–"
        }

        viewModel.currentSong.observe(viewLifecycleOwner) { song ->
            if (song != null) {
                binding.tvNowScrobbling.text = "▲ ${song.title} — ${song.artist}"
                binding.tvNowScrobbling.visibility = View.VISIBLE
                // Scrobble if session active
                val sk = prefs.lastFmSessionKey
                if (sk.isNotEmpty()) {
                    lifecycleScope.launch(Dispatchers.IO) {
                        LastFmApi.scrobble(song.artist, song.title, song.album, sk)
                    }
                }
            } else {
                binding.tvNowScrobbling.visibility = View.GONE
            }
        }
    }

    private fun showConnected(username: String) {
        binding.layoutLogin.visibility     = View.GONE
        binding.layoutConnected.visibility = View.VISIBLE
        binding.tvUsername.text            = "@$username"
        binding.tvStatus.text              = "● connected to last.fm"
    }

    private fun showLoginForm() {
        binding.layoutLogin.visibility     = View.VISIBLE
        binding.layoutConnected.visibility = View.GONE
        binding.tvStatus.text              = "not connected"
        binding.tvNowScrobbling.visibility = View.GONE
    }

    private fun loadStats(username: String) {
        lifecycleScope.launch {
            val result = withContext(Dispatchers.IO) {
                try { LastFmApi.getUserInfo(username) } catch (e: Exception) { null }
            }
            if (_binding == null) return@launch
            result?.let { info ->
                binding.tvScrobbles.text    = formatCount(info.scrobbles)
                binding.tvArtistsCount.text = formatCount(info.artistCount)
            }

            val tracks = withContext(Dispatchers.IO) {
                try { LastFmApi.getRecentTracks(username, limit = 20) } catch (e: Exception) { emptyList() }
            }
            if (_binding == null) return@launch
            adapter.submitList(tracks)
        }
    }

    private fun formatCount(n: Long): String = when {
        n >= 1_000_000 -> "%.1fM".format(n / 1_000_000f)
        n >= 1_000     -> "%.1fK".format(n / 1_000f)
        else           -> n.toString()
    }

    override fun onDestroyView() { _binding = null; super.onDestroyView() }
}
