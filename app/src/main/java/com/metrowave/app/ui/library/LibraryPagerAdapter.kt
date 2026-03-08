package com.metrowave.app.ui.library

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.metrowave.app.ui.album.AlbumsFragment
import com.metrowave.app.ui.artist.ArtistsFragment
import com.metrowave.app.ui.equalizer.EqualizerFragment
import com.metrowave.app.ui.lastfm.LastFmFragment
import com.metrowave.app.ui.nowplaying.NowPlayingFragment

class LibraryPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 6
    override fun createFragment(position: Int): Fragment = when (position) {
        0    -> NowPlayingFragment()
        1    -> SongsFragment()
        2    -> ArtistsFragment()
        3    -> AlbumsFragment()
        4    -> EqualizerFragment()
        5    -> LastFmFragment()
        else -> NowPlayingFragment()
    }
}
