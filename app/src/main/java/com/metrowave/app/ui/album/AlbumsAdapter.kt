package com.metrowave.app.ui.album

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.R
import com.metrowave.app.data.model.Album
import com.metrowave.app.databinding.ItemAlbumBinding

class AlbumsAdapter(
    private val onAlbumClick: (Album) -> Unit
) : ListAdapter<Album, AlbumsAdapter.VH>(DIFF) {

    inner class VH(val b: ItemAlbumBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(album: Album) {
            b.tvTitle.text     = album.title
            b.tvArtist.text    = album.artist
            b.tvSongCount.text = "${album.songCount}"
            Glide.with(b.root.context)
                .load(album.albumArtUri)
                .placeholder(R.drawable.ic_album_placeholder)
                .error(R.drawable.ic_album_placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .into(b.ivAlbumArt)
            b.root.setOnClickListener { onAlbumClick(album) }
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemAlbumBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Album>() {
            override fun areItemsTheSame(a: Album, b: Album) = a.id == b.id
            override fun areContentsTheSame(a: Album, b: Album) = a == b
        }
    }
}
