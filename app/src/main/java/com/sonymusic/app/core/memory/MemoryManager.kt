package com.sonymusic.app.core.memory

import android.content.ComponentCallbacks2
import android.content.Context
import android.content.res.Configuration
import coil.ImageLoader
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * Manages OS low-memory callbacks and coordinates memory trim actions across
 * image caches, audio buffers, and repository caches.
 */
@Singleton
class MemoryManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val imageLoader: ImageLoader
) : ComponentCallbacks2 {

    private val _memoryTrimEvents = MutableSharedFlow<Int>(extraBufferCapacity = 16)
    val memoryTrimEvents: SharedFlow<Int> = _memoryTrimEvents.asSharedFlow()

    fun registerCallbacks() {
        context.registerComponentCallbacks(this)
    }

    fun unregisterCallbacks() {
        context.unregisterComponentCallbacks(this)
    }

    override fun onTrimMemory(level: Int) {
        _memoryTrimEvents.tryEmit(level)

        when (level) {
            ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL,
            ComponentCallbacks2.TRIM_MEMORY_COMPLETE -> {
                // System is critically low on memory. Evict 100% of bitmap cache.
                imageLoader.memoryCache?.clear()
                System.gc()
            }
            ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW,
            ComponentCallbacks2.TRIM_MEMORY_MODERATE,
            ComponentCallbacks2.TRIM_MEMORY_BACKGROUND -> {
                // Evict 50% of bitmap cache on moderate memory pressure.
                imageLoader.memoryCache?.let { cache ->
                    cache.trimMemory(level)
                }
            }
            else -> {
                imageLoader.memoryCache?.trimMemory(level)
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        // No-op for memory manager
    }

    override fun onLowMemory() {
        onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_COMPLETE)
    }
}
