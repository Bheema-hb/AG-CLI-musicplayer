package com.sonymusic.app.di

import com.sonymusic.app.presentation.player.visualizer.AudioVisualizerEngine
import com.sonymusic.app.presentation.player.visualizer.VisualizerEngine
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class VisualizerModule {

    @Binds
    @Singleton
    abstract fun bindVisualizerEngine(
        impl: AudioVisualizerEngine
    ): VisualizerEngine
}
