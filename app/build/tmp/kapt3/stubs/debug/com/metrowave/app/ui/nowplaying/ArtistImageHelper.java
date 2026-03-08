package com.metrowave.app.ui.nowplaying;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JD\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/metrowave/app/ui/nowplaying/ArtistImageHelper;", "", "()V", "loadArtistBackground", "", "context", "Landroid/content/Context;", "artistName", "", "albumArtUri", "Landroid/net/Uri;", "imageView", "Landroid/widget/ImageView;", "blurRadius", "", "blurSampling", "(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;Landroid/widget/ImageView;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ArtistImageHelper {
    @org.jetbrains.annotations.NotNull()
    public static final com.metrowave.app.ui.nowplaying.ArtistImageHelper INSTANCE = null;
    
    private ArtistImageHelper() {
        super();
    }
    
    /**
     * Loads artist background image into [imageView] with soft blur.
     * Priority: Last.fm extralarge → MusicBrainz → local album art → dark gradient
     * Call from a coroutine scope.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object loadArtistBackground(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String artistName, @org.jetbrains.annotations.Nullable()
    android.net.Uri albumArtUri, @org.jetbrains.annotations.NotNull()
    android.widget.ImageView imageView, int blurRadius, int blurSampling, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}