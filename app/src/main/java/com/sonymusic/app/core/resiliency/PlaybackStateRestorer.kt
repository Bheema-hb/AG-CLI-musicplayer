package com.sonymusic.app.core.resiliency

import android.util.Log
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import com.sonymusic.app.core.database.entity.PlaybackStateEntity
import com.sonymusic.app.domain.repository.PlaybackStateRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlaybackStateRestorer @Inject constructor(
    private val repository: PlaybackStateRepository
) {

    suspend fun restorePlaybackState(player: Player): PlaybackStateEntity? {
        val savedState = repository.getLastState() ?: return null

        try {
            if (savedState.songId.isNotEmpty()) {
                val queueIds = savedState.queueMediaIds
                    .split(",")
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }

                val mediaItems = if (queueIds.isNotEmpty()) {
                    queueIds.map { MediaItem.Builder().setMediaId(it).build() }
                } else {
                    listOf(MediaItem.Builder().setMediaId(savedState.songId).build())
                }

                val targetIndex = mediaItems.indexOfFirst {
                    it.mediaId == savedState.songId
                }.coerceAtLeast(0)

                player.setMediaItems(mediaItems, targetIndex, savedState.positionMs)
                player.shuffleModeEnabled = savedState.shuffleMode
                player.repeatMode = savedState.repeatMode
                player.prepare()
                player.pause() // Always restore in PAUSED state post process death
                try {
                    Log.d(TAG, "Restored playback state: songId=${savedState.songId}, posMs=${savedState.positionMs}")
                } catch (t: Throwable) {
                    // Log stub guard for unit tests
                }
            }
        } catch (e: Exception) {
            try {
                Log.e(TAG, "Error restoring playback state: ${e.message}", e)
            } catch (t: Throwable) {
                // Log stub guard for unit tests
            }
        }

        return savedState
    }

    suspend fun persistCurrentState(
        songId: String,
        positionMs: Long,
        isPlaying: Boolean = false,
        shuffleMode: Boolean = false,
        repeatMode: Int = Player.REPEAT_MODE_OFF,
        queueMediaIds: List<String> = emptyList()
    ) {
        val entity = PlaybackStateEntity(
            songId = songId,
            positionMs = positionMs,
            isPlaying = isPlaying,
            shuffleMode = shuffleMode,
            repeatMode = repeatMode,
            queueMediaIds = queueMediaIds.joinToString(",")
        )
        repository.saveState(entity)
    }

    companion object {
        private const val TAG = "PlaybackStateRestorer"
    }
}
