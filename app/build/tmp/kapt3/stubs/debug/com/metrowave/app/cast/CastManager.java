package com.metrowave.app.cast;

/**
 * Manages Chromecast session. To fully enable:
 * 1. Create a Cast Application in Google Cast Developer Console
 * 2. Replace APP_ID with your registered application ID
 * 3. Add cast_expanded_controller_activity to your res/xml/
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/metrowave/app/cast/CastManager;", "", "()V", "APP_ID", "", "castContext", "Lcom/google/android/gms/cast/framework/CastContext;", "sessionListeners", "", "Lcom/metrowave/app/cast/CastManager$CastSessionListener;", "addListener", "", "l", "getCastContext", "init", "context", "Landroid/content/Context;", "isConnected", "", "removeListener", "CastSessionListener", "app_debug"})
public final class CastManager {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String APP_ID = "CC1AD845";
    @org.jetbrains.annotations.Nullable()
    private static com.google.android.gms.cast.framework.CastContext castContext;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.metrowave.app.cast.CastManager.CastSessionListener> sessionListeners = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.metrowave.app.cast.CastManager INSTANCE = null;
    
    private CastManager() {
        super();
    }
    
    public final void init(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean isConnected() {
        return false;
    }
    
    public final void addListener(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.cast.CastManager.CastSessionListener l) {
    }
    
    public final void removeListener(@org.jetbrains.annotations.NotNull()
    com.metrowave.app.cast.CastManager.CastSessionListener l) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.google.android.gms.cast.framework.CastContext getCastContext() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005"}, d2 = {"Lcom/metrowave/app/cast/CastManager$CastSessionListener;", "", "onCastConnected", "", "onCastDisconnected", "app_debug"})
    public static abstract interface CastSessionListener {
        
        public abstract void onCastConnected();
        
        public abstract void onCastDisconnected();
    }
}