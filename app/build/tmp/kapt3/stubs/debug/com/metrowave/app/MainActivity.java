package com.metrowave.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0016J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010\'\u001a\u00020!H\u0014J\u0010\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\rH\u0016J\u0012\u0010*\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0018\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0017H\u0002J\b\u00100\u001a\u00020!H\u0002J\b\u00101\u001a\u00020!H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u00062"}, d2 = {"Lcom/metrowave/app/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/metrowave/app/service/MusicService$PlaybackListener;", "()V", "binding", "Lcom/metrowave/app/databinding/ActivityMainBinding;", "getBinding", "()Lcom/metrowave/app/databinding/ActivityMainBinding;", "setBinding", "(Lcom/metrowave/app/databinding/ActivityMainBinding;)V", "handler", "Landroid/os/Handler;", "isBound", "", "miniProgressRunnable", "Ljava/lang/Runnable;", "musicService", "Lcom/metrowave/app/service/MusicService;", "getMusicService", "()Lcom/metrowave/app/service/MusicService;", "setMusicService", "(Lcom/metrowave/app/service/MusicService;)V", "pendingRestore", "Lcom/metrowave/app/viewmodel/PlayerViewModel$RestoreState;", "serviceConnection", "Landroid/content/ServiceConnection;", "viewModel", "Lcom/metrowave/app/viewmodel/PlayerViewModel;", "getViewModel", "()Lcom/metrowave/app/viewmodel/PlayerViewModel;", "setViewModel", "(Lcom/metrowave/app/viewmodel/PlayerViewModel;)V", "bindMusicService", "", "observeViewModel", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPlayStateChanged", "isPlaying", "onSongChanged", "song", "Lcom/metrowave/app/data/model/Song;", "performRestore", "svc", "restore", "setupMiniPlayer", "setupViewPager", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity implements com.metrowave.app.service.MusicService.PlaybackListener {
    public com.metrowave.app.databinding.ActivityMainBinding binding;
    public com.metrowave.app.viewmodel.PlayerViewModel viewModel;
    @org.jetbrains.annotations.Nullable()
    private com.metrowave.app.service.MusicService musicService;
    private boolean isBound = false;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler handler = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Runnable miniProgressRunnable;
    @org.jetbrains.annotations.NotNull()
    private final android.content.ServiceConnection serviceConnection = null;
    @org.jetbrains.annotations.Nullable()
    private com.metrowave.app.viewmodel.PlayerViewModel.RestoreState pendingRestore;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.metrowave.app.databinding.ActivityMainBinding getBinding() {
        return null;
    }
    
    public final void setBinding(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.databinding.ActivityMainBinding p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.metrowave.app.viewmodel.PlayerViewModel getViewModel() {
        return null;
    }
    
    public final void setViewModel(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.viewmodel.PlayerViewModel p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.metrowave.app.service.MusicService getMusicService() {
        return null;
    }
    
    public final void setMusicService(@org.jetbrains.annotations.Nullable()
    com.metrowave.app.service.MusicService p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupViewPager() {
    }
    
    private final void setupMiniPlayer() {
    }
    
    private final void observeViewModel() {
    }
    
    private final void performRestore(com.metrowave.app.service.MusicService svc, com.metrowave.app.viewmodel.PlayerViewModel.RestoreState restore) {
    }
    
    private final void bindMusicService() {
    }
    
    @java.lang.Override()
    public void onBackPressed() {
    }
    
    @java.lang.Override()
    public void onSongChanged(@org.jetbrains.annotations.Nullable()
    com.metrowave.app.data.model.Song song) {
    }
    
    @java.lang.Override()
    public void onPlayStateChanged(boolean isPlaying) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
}