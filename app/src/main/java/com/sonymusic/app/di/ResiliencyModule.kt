package com.sonymusic.app.di

import android.content.Context
import androidx.room.Room
import com.sonymusic.app.core.database.AppDatabase
import com.sonymusic.app.core.database.dao.PlaybackStateDao
import com.sonymusic.app.data.repository.PlaybackStateRepositoryImpl
import com.sonymusic.app.domain.repository.PlaybackStateRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ResiliencyModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "sonymusic_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun providePlaybackStateDao(database: AppDatabase): PlaybackStateDao {
        return database.playbackStateDao()
    }

    @Provides
    @Singleton
    fun providePlaybackStateRepository(
        playbackStateDao: PlaybackStateDao
    ): PlaybackStateRepository {
        return PlaybackStateRepositoryImpl(playbackStateDao)
    }
}
