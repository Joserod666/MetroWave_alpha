package com.metrowave.app.ui.library

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.R
import com.metrowave.app.data.model.Song
import com.metrowave.app.databinding.ItemSongBinding

class SongsAdapter(
    private val onSongClick: (Song, List<Song>) -> Unit
) : ListAdapter<Song, SongsAdapter.VH>(DIFF) {

    inner class VH(val b: ItemSongBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(song: Song) {
            b.tvTitle.text    = song.title
            b.tvArtist.text   = song.artist
            b.tvDuration.text = song.durationFormatted
            Glide.with(b.root.context)
                .load(song.albumArtUri)
                .placeholder(R.drawable.ic_album_placeholder)
                .error(R.drawable.ic_album_placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .into(b.ivAlbumArt)
            b.root.setOnClickListener {
                val list = currentList.toList()
                onSongClick(song, list)
            }
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemSongBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Song>() {
            override fun areItemsTheSame(a: Song, b: Song) = a.id == b.id
            override fun areContentsTheSame(a: Song, b: Song) = a == b
        }
    }
}
