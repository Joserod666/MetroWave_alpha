package com.metrowave.app

import android.app.Application
import com.metrowave.app.cast.CastManager

class MetroWaveApp : Application() {
    override fun onCreate() {
        super.onCreate()
        try { CastManager.init(this) } catch (e: Exception) { /* Cast not available */ }
    }
}
