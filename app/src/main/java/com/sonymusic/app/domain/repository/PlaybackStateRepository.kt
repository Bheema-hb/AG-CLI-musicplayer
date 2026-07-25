package com.sonymusic.app.domain.repository

import com.sonymusic.app.core.database.entity.PlaybackStateEntity

interface PlaybackStateRepository {
    suspend fun saveState(state: PlaybackStateEntity)
    suspend fun getLastState(): PlaybackStateEntity?
    suspend fun clearState()
}
