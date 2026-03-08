package com.metrowave.app.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R0\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00168F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u000e\u0010%\u001a\u00020&X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\'\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R$\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020*8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/\u00a8\u00060"}, d2 = {"Lcom/metrowave/app/data/local/PreferencesManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "v", "", "lastFmSessionKey", "getLastFmSessionKey", "()Ljava/lang/String;", "setLastFmSessionKey", "(Ljava/lang/String;)V", "lastFmUsername", "getLastFmUsername", "setLastFmUsername", "", "lastPosition", "getLastPosition", "()J", "setLastPosition", "(J)V", "ids", "", "lastQueueIds", "getLastQueueIds", "()Ljava/util/List;", "setLastQueueIds", "(Ljava/util/List;)V", "", "lastQueueIndex", "getLastQueueIndex", "()I", "setLastQueueIndex", "(I)V", "lastSongId", "getLastSongId", "setLastSongId", "prefs", "Landroid/content/SharedPreferences;", "repeatMode", "getRepeatMode", "setRepeatMode", "", "shuffleOn", "getShuffleOn", "()Z", "setShuffleOn", "(Z)V", "app_debug"})
public final class PreferencesManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    
    public PreferencesManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final long getLastSongId() {
        return 0L;
    }
    
    public final void setLastSongId(long v) {
    }
    
    public final long getLastPosition() {
        return 0L;
    }
    
    public final void setLastPosition(long v) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.Long> getLastQueueIds() {
        return null;
    }
    
    public final void setLastQueueIds(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.Long> ids) {
    }
    
    public final int getLastQueueIndex() {
        return 0;
    }
    
    public final void setLastQueueIndex(int v) {
    }
    
    public final boolean getShuffleOn() {
        return false;
    }
    
    public final void setShuffleOn(boolean v) {
    }
    
    public final int getRepeatMode() {
        return 0;
    }
    
    public final void setRepeatMode(int v) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastFmSessionKey() {
        return null;
    }
    
    public final void setLastFmSessionKey(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastFmUsername() {
        return null;
    }
    
    public final void setLastFmUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String v) {
    }
}