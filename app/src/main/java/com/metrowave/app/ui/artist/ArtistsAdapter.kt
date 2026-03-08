package com.metrowave.app.ui.artist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.metrowave.app.data.model.Artist
import com.metrowave.app.databinding.ItemArtistBinding

class ArtistsAdapter(
    private val onArtistClick: (Artist) -> Unit
) : ListAdapter<Artist, ArtistsAdapter.VH>(DIFF) {

    inner class VH(val b: ItemArtistBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(artist: Artist) {
            b.tvArtistName.text  = artist.name
            b.tvAvatarLetter.text = artist.name.firstOrNull()?.uppercaseChar()?.toString() ?: "?"
            b.tvSongCount.text   = "${artist.songCount} songs"
            b.tvArtistYear.text  = ""
            b.root.setOnClickListener { onArtistClick(artist) }
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemArtistBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Artist>() {
            override fun areItemsTheSame(a: Artist, b: Artist) = a.name == b.name
            override fun areContentsTheSame(a: Artist, b: Artist) = a == b
        }
    }
}
