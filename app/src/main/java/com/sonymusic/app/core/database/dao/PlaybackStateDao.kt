package com.sonymusic.app.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sonymusic.app.core.database.entity.PlaybackStateEntity

@Dao
interface PlaybackStateDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePlaybackState(state: PlaybackStateEntity)

    @Query("SELECT * FROM playback_state WHERE id = :id LIMIT 1")
    suspend fun getPlaybackState(id: Int = PlaybackStateEntity.DEFAULT_STATE_ID): PlaybackStateEntity?

    @Query("DELETE FROM playback_state WHERE id = :id")
    suspend fun clearPlaybackState(id: Int = PlaybackStateEntity.DEFAULT_STATE_ID)
}
