package com.sonymusic.app

import android.app.Application
import androidx.lifecycle.ProcessLifecycleOwner
import com.sonymusic.app.core.lifecycle.AppLifecycleObserver
import com.sonymusic.app.core.memory.MemoryManager
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class SonyMusicApplication : Application() {

    @Inject
    lateinit var memoryManager: MemoryManager

    @Inject
    lateinit var appLifecycleObserver: AppLifecycleObserver

    override fun onCreate() {
        super.onCreate()
        memoryManager.registerCallbacks()
        ProcessLifecycleOwner.get().lifecycle.addObserver(appLifecycleObserver)
    }
}
