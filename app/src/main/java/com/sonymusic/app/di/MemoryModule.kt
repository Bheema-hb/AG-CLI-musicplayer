package com.sonymusic.app.di

import android.content.Context
import coil.ImageLoader
import com.sonymusic.app.core.lifecycle.AppLifecycleObserver
import com.sonymusic.app.core.lifecycle.MediaControllerLifecycleObserver
import com.sonymusic.app.core.memory.ImageMemoryCacheConfig
import com.sonymusic.app.core.memory.MemoryManager
import com.sonymusic.app.core.memory.VisualizerMemoryGuard
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt Dependency Injection module providing memory management singletons.
 * Guarantees zero Activity context references in singleton scope.
 */
@Module
@InstallIn(SingletonComponent::class)
object MemoryModule {

    @Provides
    @Singleton
    fun provideImageLoader(
        @ApplicationContext context: Context
    ): ImageLoader {
        return ImageMemoryCacheConfig.createImageLoader(context)
    }

    @Provides
    @Singleton
    fun provideMemoryManager(
        @ApplicationContext context: Context,
        imageLoader: ImageLoader
    ): MemoryManager {
        return MemoryManager(context, imageLoader).apply {
            registerCallbacks()
        }
    }

    @Provides
    @Singleton
    fun provideVisualizerMemoryGuard(): VisualizerMemoryGuard {
        return VisualizerMemoryGuard()
    }

    @Provides
    @Singleton
    fun provideAppLifecycleObserver(): AppLifecycleObserver {
        return AppLifecycleObserver()
    }

    @Provides
    @Singleton
    fun provideMediaControllerLifecycleObserver(): MediaControllerLifecycleObserver {
        return MediaControllerLifecycleObserver()
    }
}
