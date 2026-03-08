package com.metrowave.app.service;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 W2\u00020\u0001:\u0003WXYB\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001bJ\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\b\u00102\u001a\u00020,H\u0002J\u0006\u00103\u001a\u000204J\b\u00105\u001a\u0004\u0018\u00010\u000fJ\u0006\u00106\u001a\u000204J\b\u00107\u001a\u00020,H\u0002J\u0006\u00108\u001a\u00020\u0014J\u0010\u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020\u000fH\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020,H\u0016J\b\u0010@\u001a\u00020,H\u0016J\"\u0010A\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010B\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u0004H\u0016J\u0006\u0010D\u001a\u00020,J\u0006\u0010E\u001a\u00020,J\u000e\u0010F\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001bJ$\u0010G\u001a\u00020,2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u000204J\u0006\u0010K\u001a\u00020,J\b\u0010L\u001a\u00020,H\u0002J\u000e\u0010M\u001a\u00020,2\u0006\u0010N\u001a\u000204J\u001e\u0010O\u001a\u00020,2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010P\u001a\u00020\u0004J\u0006\u0010Q\u001a\u00020,J\u0006\u0010R\u001a\u00020,J\u0006\u0010S\u001a\u00020,J\u001a\u0010T\u001a\u00020,2\u0006\u0010:\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\b\u0010U\u001a\u00020,H\u0002J\b\u0010V\u001a\u00020,H\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0007\u001a\u00060\bR\u00020\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0006R*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.\u00a2\u0006\u0002\n\u0000R$\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006Z"}, d2 = {"Lcom/metrowave/app/service/MusicService;", "Landroidx/lifecycle/LifecycleService;", "()V", "audioSessionId", "", "getAudioSessionId", "()I", "binder", "Lcom/metrowave/app/service/MusicService$MusicBinder;", "getBinder", "()Lcom/metrowave/app/service/MusicService$MusicBinder;", "<set-?>", "currentIndex", "getCurrentIndex", "", "Lcom/metrowave/app/data/model/Song;", "currentQueue", "getCurrentQueue", "()Ljava/util/List;", "v", "", "isShuffleOn", "()Z", "setShuffleOn", "(Z)V", "listeners", "", "Lcom/metrowave/app/service/MusicService$PlaybackListener;", "mediaSession", "Landroid/support/v4/media/session/MediaSessionCompat;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "prefs", "Lcom/metrowave/app/data/local/PreferencesManager;", "repeatMode", "getRepeatMode", "setRepeatMode", "(I)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sessionCallback", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "shuffledIndices", "addListener", "", "l", "buildNotification", "Landroid/app/Notification;", "art", "Landroid/graphics/Bitmap;", "createNotificationChannel", "getCurrentPosition", "", "getCurrentSong", "getDuration", "handleSongEnded", "isPlaying", "loadArtForNotification", "song", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "pause", "playCurrentSong", "removeListener", "restoreQueue", "songs", "index", "position", "resume", "saveState", "seekTo", "posMs", "setQueue", "startIndex", "skipToNext", "skipToPrevious", "togglePlayPause", "updateMediaSessionMetadata", "updateNotification", "updatePlaybackState", "Companion", "MusicBinder", "PlaybackListener", "app_debug"})
public final class MusicService extends androidx.lifecycle.LifecycleService {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CHANNEL_ID = "metrowave_playback";
    public static final int NOTIFICATION_ID = 1;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_PLAY_PAUSE = "com.metrowave.PLAY_PAUSE";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_NEXT = "com.metrowave.NEXT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_PREV = "com.metrowave.PREV";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_STOP = "com.metrowave.STOP";
    private androidx.media3.exoplayer.ExoPlayer player;
    private android.support.v4.media.session.MediaSessionCompat mediaSession;
    private com.metrowave.app.data.local.PreferencesManager prefs;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private final com.metrowave.app.service.MusicService.MusicBinder binder = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.metrowave.app.data.model.Song> currentQueue;
    private int currentIndex = -1;
    private boolean isShuffleOn = false;
    private int repeatMode = androidx.media3.common.Player.REPEAT_MODE_OFF;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<java.lang.Integer> shuffledIndices;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.metrowave.app.service.MusicService.PlaybackListener> listeners = null;
    @org.jetbrains.annotations.NotNull()
    private final android.support.v4.media.session.MediaSessionCompat.Callback sessionCallback = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.metrowave.app.service.MusicService.Companion Companion = null;
    
    public MusicService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.metrowave.app.service.MusicService.MusicBinder getBinder() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.metrowave.app.data.model.Song> getCurrentQueue() {
        return null;
    }
    
    public final int getCurrentIndex() {
        return 0;
    }
    
    public final boolean isShuffleOn() {
        return false;
    }
    
    public final void setShuffleOn(boolean v) {
    }
    
    public final int getRepeatMode() {
        return 0;
    }
    
    public final void setRepeatMode(int v) {
    }
    
    public final int getAudioSessionId() {
        return 0;
    }
    
    public final void addListener(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.service.MusicService.PlaybackListener l) {
    }
    
    public final void removeListener(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.service.MusicService.PlaybackListener l) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.os.IBinder onBind(@org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
        return null;
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    public final void setQueue(@org.jetbrains.annotations.NotNull()
    java.util.List<com.metrowave.app.data.model.Song> songs, int startIndex) {
    }
    
    public final void restoreQueue(@org.jetbrains.annotations.NotNull()
    java.util.List<com.metrowave.app.data.model.Song> songs, int index, long position) {
    }
    
    public final void playCurrentSong() {
    }
    
    public final void togglePlayPause() {
    }
    
    public final void resume() {
    }
    
    public final void pause() {
    }
    
    public final boolean isPlaying() {
        return false;
    }
    
    public final void skipToNext() {
    }
    
    public final void skipToPrevious() {
    }
    
    public final void seekTo(long posMs) {
    }
    
    public final long getCurrentPosition() {
        return 0L;
    }
    
    public final long getDuration() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.metrowave.app.data.model.Song getCurrentSong() {
        return null;
    }
    
    private final void saveState() {
    }
    
    private final void handleSongEnded() {
    }
    
    private final void updateMediaSessionMetadata(com.metrowave.app.data.model.Song song, android.graphics.Bitmap art) {
    }
    
    private final void updatePlaybackState() {
    }
    
    private final void loadArtForNotification(com.metrowave.app.data.model.Song song) {
    }
    
    private final void updateNotification() {
    }
    
    private final android.app.Notification buildNotification(android.graphics.Bitmap art) {
        return null;
    }
    
    private final void createNotificationChannel() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/metrowave/app/service/MusicService$Companion;", "", "()V", "ACTION_NEXT", "", "ACTION_PLAY_PAUSE", "ACTION_PREV", "ACTION_STOP", "CHANNEL_ID", "NOTIFICATION_ID", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/metrowave/app/service/MusicService$MusicBinder;", "Landroid/os/Binder;", "(Lcom/metrowave/app/service/MusicService;)V", "getService", "Lcom/metrowave/app/service/MusicService;", "app_debug"})
    public final class MusicBinder extends android.os.Binder {
        
        public MusicBinder() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.metrowave.app.service.MusicService getService() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&\u00a8\u0006\t"}, d2 = {"Lcom/metrowave/app/service/MusicService$PlaybackListener;", "", "onPlayStateChanged", "", "isPlaying", "", "onSongChanged", "song", "Lcom/metrowave/app/data/model/Song;", "app_debug"})
    public static abstract interface PlaybackListener {
        
        public abstract void onSongChanged(@org.jetbrains.annotations.Nullable()
        com.metrowave.app.data.model.Song song);
        
        public abstract void onPlayStateChanged(boolean isPlaying);
    }
}