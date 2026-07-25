package com.sonymusic.app.core.memory

import android.content.Context
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import coil.request.CachePolicy

/**
 * Factory for creating a memory-bounded, downsampling Coil ImageLoader instance.
 * Caps bitmap memory cache at 25% of available JVM max heap.
 */
object ImageMemoryCacheConfig {

    private const val MAX_HEAP_MEMORY_PERCENTAGE = 0.25
    private const val MAX_DISK_CACHE_SIZE_BYTES = 50L * 1024L * 1024L // 50 MB

    fun createImageLoader(context: Context): ImageLoader {
        return ImageLoader.Builder(context)
            .memoryCache {
                MemoryCache.Builder(context)
                    .maxSizePercent(MAX_HEAP_MEMORY_PERCENTAGE)
                    .strongToWeakMemoryCacheThreshold(MAX_HEAP_MEMORY_PERCENTAGE)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("album_art_cache"))
                    .maxSizeBytes(MAX_DISK_CACHE_SIZE_BYTES)
                    .build()
            }
            .respectCacheHeaders(false)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .diskCachePolicy(CachePolicy.ENABLED)
            .crossfade(true)
            .build()
    }
}
