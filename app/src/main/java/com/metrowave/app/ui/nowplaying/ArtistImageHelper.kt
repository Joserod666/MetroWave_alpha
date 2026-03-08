package com.metrowave.app.ui.nowplaying

import android.content.Context
import android.net.Uri
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.metrowave.app.R
import com.metrowave.app.data.remote.LastFmApi
import com.metrowave.app.data.remote.MusicBrainzApi
import jp.wasabeef.glide.transformations.BlurTransformation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object ArtistImageHelper {

    /**
     * Loads artist background image into [imageView] with soft blur.
     * Priority: Last.fm extralarge → MusicBrainz → local album art → dark gradient
     * Call from a coroutine scope.
     */
    suspend fun loadArtistBackground(
        context: Context,
        artistName: String,
        albumArtUri: Uri?,
        imageView: ImageView,
        blurRadius: Int = 10,
        blurSampling: Int = 2
    ) {
        // 1. Try Last.fm
        val lastFmUrl = withContext(Dispatchers.IO) {
            try { LastFmApi.getArtistImageUrl(artistName) } catch (e: Exception) { null }
        }

        if (!lastFmUrl.isNullOrEmpty()) {
            Glide.with(context)
                .load(lastFmUrl)
                .transform(BlurTransformation(blurRadius, blurSampling))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(R.drawable.bg_no_artist)
                .error(R.drawable.bg_no_artist)
                .into(imageView)
            return
        }

        // 2. Try MusicBrainz + Cover Art Archive
        val mbUrl = withContext(Dispatchers.IO) {
            try { MusicBrainzApi.getArtistImageUrl(artistName) } catch (e: Exception) { null }
        }

        if (!mbUrl.isNullOrEmpty()) {
            Glide.with(context)
                .load(mbUrl)
                .transform(BlurTransformation(blurRadius, blurSampling))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(R.drawable.bg_no_artist)
                .error(R.drawable.bg_no_artist)
                .into(imageView)
            return
        }

        // 3. Fallback: local album art blurred
        if (albumArtUri != null) {
            Glide.with(context)
                .load(albumArtUri)
                .transform(BlurTransformation(14, 3))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(R.drawable.bg_no_artist)
                .into(imageView)
            return
        }

        // 4. Dark gradient placeholder
        imageView.setImageResource(R.drawable.bg_no_artist)
    }
}
