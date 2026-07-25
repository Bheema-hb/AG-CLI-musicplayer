package com.sonymusic.app.data.repository

import com.sonymusic.app.core.database.dao.PlaybackStateDao
import com.sonymusic.app.core.database.entity.PlaybackStateEntity
import com.sonymusic.app.domain.repository.PlaybackStateRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlaybackStateRepositoryImpl @Inject constructor(
    private val playbackStateDao: PlaybackStateDao
) : PlaybackStateRepository {

    override suspend fun saveState(state: PlaybackStateEntity) {
        playbackStateDao.savePlaybackState(state)
    }

    override suspend fun getLastState(): PlaybackStateEntity? {
        return playbackStateDao.getPlaybackState()
    }

    override suspend fun clearState() {
        playbackStateDao.clearPlaybackState()
    }
}
