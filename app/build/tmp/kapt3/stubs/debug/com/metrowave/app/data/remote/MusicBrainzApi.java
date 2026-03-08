package com.metrowave.app.data.remote;

/**
 * MusicBrainz + Cover Art Archive — free, no API key needed.
 * Used as fallback when Last.fm has no artist image.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/metrowave/app/data/remote/MusicBrainzApi;", "", "()V", "CAA_BASE", "", "MB_BASE", "getArtistImageUrl", "artistName", "app_debug"})
public final class MusicBrainzApi {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String MB_BASE = "https://musicbrainz.org/ws/2";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CAA_BASE = "https://coverartarchive.org/release";
    @org.jetbrains.annotations.NotNull()
    public static final com.metrowave.app.data.remote.MusicBrainzApi INSTANCE = null;
    
    private MusicBrainzApi() {
        super();
    }
    
    /**
     * Search MusicBrainz for an artist MBID, then get their image
     * from the Cover Art Archive via a release lookup.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getArtistImageUrl(@org.jetbrains.annotations.NotNull()
    java.lang.String artistName) {
        return null;
    }
}