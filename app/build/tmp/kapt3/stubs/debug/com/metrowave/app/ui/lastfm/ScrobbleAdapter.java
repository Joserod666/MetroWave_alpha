package com.metrowave.app.ui.lastfm;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000e\u000fB\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/metrowave/app/ui/lastfm/ScrobbleAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/metrowave/app/data/remote/LastFmApi$RecentTrack;", "Lcom/metrowave/app/ui/lastfm/ScrobbleAdapter$VH;", "()V", "onBindViewHolder", "", "h", "pos", "", "onCreateViewHolder", "p", "Landroid/view/ViewGroup;", "v", "Companion", "VH", "app_debug"})
public final class ScrobbleAdapter extends androidx.recyclerview.widget.ListAdapter<com.metrowave.app.data.remote.LastFmApi.RecentTrack, com.metrowave.app.ui.lastfm.ScrobbleAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.recyclerview.widget.DiffUtil.ItemCallback<com.metrowave.app.data.remote.LastFmApi.RecentTrack> DIFF = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.metrowave.app.ui.lastfm.ScrobbleAdapter.Companion Companion = null;
    
    public ScrobbleAdapter() {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.metrowave.app.ui.lastfm.ScrobbleAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup p, int v) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.ui.lastfm.ScrobbleAdapter.VH h, int pos) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/metrowave/app/ui/lastfm/ScrobbleAdapter$Companion;", "", "()V", "DIFF", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/metrowave/app/data/remote/LastFmApi$RecentTrack;", "getDIFF", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final androidx.recyclerview.widget.DiffUtil.ItemCallback<com.metrowave.app.data.remote.LastFmApi.RecentTrack> getDIFF() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lcom/metrowave/app/ui/lastfm/ScrobbleAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/metrowave/app/databinding/ItemScrobbleBinding;", "(Lcom/metrowave/app/ui/lastfm/ScrobbleAdapter;Lcom/metrowave/app/databinding/ItemScrobbleBinding;)V", "getB", "()Lcom/metrowave/app/databinding/ItemScrobbleBinding;", "bind", "", "track", "Lcom/metrowave/app/data/remote/LastFmApi$RecentTrack;", "app_debug"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.metrowave.app.databinding.ItemScrobbleBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.metrowave.app.databinding.ItemScrobbleBinding b) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.metrowave.app.databinding.ItemScrobbleBinding getB() {
            return null;
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.metrowave.app.data.remote.LastFmApi.RecentTrack track) {
        }
    }
}