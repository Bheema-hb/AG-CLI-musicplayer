package com.sonymusic.app.di

import com.sonymusic.app.service.MediaControllerManager
import com.sonymusic.app.service.MediaControllerManagerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ServiceModule {

    @Binds
    @Singleton
    abstract fun bindMediaControllerManager(
        impl: MediaControllerManagerImpl
    ): MediaControllerManager
}
