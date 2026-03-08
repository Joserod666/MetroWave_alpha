package com.metrowave.app.ui.lastfm

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.R
import com.metrowave.app.data.remote.LastFmApi
import com.metrowave.app.databinding.ItemScrobbleBinding

class ScrobbleAdapter : ListAdapter<LastFmApi.RecentTrack, ScrobbleAdapter.VH>(DIFF) {

    inner class VH(val b: ItemScrobbleBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(track: LastFmApi.RecentTrack) {
            b.tvTrackTitle.text  = track.title
            b.tvTrackArtist.text = track.artist
            b.tvNowPlaying.visibility = if (track.isNowPlaying) android.view.View.VISIBLE else android.view.View.GONE
            Glide.with(b.root.context)
                .load(track.albumArtUrl)
                .placeholder(R.drawable.ic_album_placeholder)
                .error(R.drawable.ic_album_placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .into(b.ivTrackArt)
        }
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int) =
        VH(ItemScrobbleBinding.inflate(LayoutInflater.from(p.context), p, false))

    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<LastFmApi.RecentTrack>() {
            override fun areItemsTheSame(a: LastFmApi.RecentTrack, b: LastFmApi.RecentTrack) =
                a.title == b.title && a.artist == b.artist
            override fun areContentsTheSame(a: LastFmApi.RecentTrack, b: LastFmApi.RecentTrack) = a == b
        }
    }
}
