package com.metrowave.app.cast

import android.content.Context
import com.google.android.gms.cast.framework.CastContext
import com.google.android.gms.cast.framework.CastSession
import com.google.android.gms.cast.framework.SessionManagerListener

/**
 * Manages Chromecast session. To fully enable:
 * 1. Create a Cast Application in Google Cast Developer Console
 * 2. Replace APP_ID with your registered application ID
 * 3. Add cast_expanded_controller_activity to your res/xml/
 */
object CastManager {
    const val APP_ID = "CC1AD845" // Default receiver (works without registration for testing)

    private var castContext: CastContext? = null
    private val sessionListeners = mutableListOf<CastSessionListener>()

    interface CastSessionListener {
        fun onCastConnected()
        fun onCastDisconnected()
    }

    fun init(context: Context) {
        try {
            castContext = CastContext.getSharedInstance(context)
            castContext?.sessionManager?.addSessionManagerListener(
                object : SessionManagerListener<CastSession> {
                    override fun onSessionStarted(session: CastSession, id: String) {
                        sessionListeners.forEach { it.onCastConnected() }
                    }
                    override fun onSessionEnded(session: CastSession, error: Int) {
                        sessionListeners.forEach { it.onCastDisconnected() }
                    }
                    override fun onSessionResumed(session: CastSession, wasSuspended: Boolean) {
                        sessionListeners.forEach { it.onCastConnected() }
                    }
                    override fun onSessionStarting(session: CastSession) {}
                    override fun onSessionStartFailed(session: CastSession, error: Int) {}
                    override fun onSessionEnding(session: CastSession) {}
                    override fun onSessionResuming(session: CastSession, id: String) {}
                    override fun onSessionResumeFailed(session: CastSession, error: Int) {}
                    override fun onSessionSuspended(session: CastSession, reason: Int) {}
                },
                CastSession::class.java
            )
        } catch (e: Exception) {
            // Cast not available on this device
        }
    }

    fun isConnected(): Boolean = try {
        castContext?.sessionManager?.currentCastSession?.isConnected == true
    } catch (e: Exception) { false }

    fun addListener(l: CastSessionListener) { sessionListeners.add(l) }
    fun removeListener(l: CastSessionListener) { sessionListeners.remove(l) }

    fun getCastContext(): CastContext? = castContext
}
