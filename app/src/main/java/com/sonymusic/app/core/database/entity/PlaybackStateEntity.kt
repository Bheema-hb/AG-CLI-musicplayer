package com.sonymusic.app.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "playback_state")
data class PlaybackStateEntity(
    @PrimaryKey
    val id: Int = DEFAULT_STATE_ID,
    val songId: String,
    val positionMs: Long,
    val isPlaying: Boolean,
    val shuffleMode: Boolean,
    val repeatMode: Int,
    val queueMediaIds: String, // Comma-separated media IDs or JSON
    val timestamp: Long = System.currentTimeMillis()
) {
    companion object {
        const val DEFAULT_STATE_ID = 1
    }
}
