package com.sonymusic.app.core.resiliency

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlaybackErrorHandler @Inject constructor(
    @ApplicationContext private val context: Context
) : Player.Listener {

    private var lastToastTime = 0L
    private var onErrorEventListener: ((PlaybackResiliencyEvent.PlaybackError) -> Unit)? = null

    fun setOnErrorEventListener(listener: ((PlaybackResiliencyEvent.PlaybackError) -> Unit)?) {
        this.onErrorEventListener = listener
    }

    override fun onPlayerError(error: PlaybackException) {
        showToastAlert()
        val mediaId: String? = null
        try {
            Log.e(TAG, "Playback error [code=${error.errorCode}]: ${error.message}", error)
        } catch (t: Throwable) {
            // JVM Unit test log stub guard
        }

        onErrorEventListener?.invoke(
            PlaybackResiliencyEvent.PlaybackError(
                errorCode = error.errorCode,
                errorMessage = error.message ?: "Unknown playback error",
                mediaId = mediaId,
                autoSkipped = true
            )
        )
    }

    fun showToastAlert() {
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastToastTime > TOAST_THROTTLE_MS) {
            try {
                Toast.makeText(
                    context,
                    "Unable to play this audio file",
                    Toast.LENGTH_SHORT
                ).show()
            } catch (t: Throwable) {
                // JVM Unit test toast stub guard
            }
            lastToastTime = currentTime
        }
    }

    fun handleCorruptedTrackAutoSkip(player: Player) {
        if (player.hasNextMediaItem()) {
            player.seekToNextMediaItem()
            player.prepare()
            player.play()
        } else {
            player.pause()
        }
    }

    companion object {
        private const val TAG = "PlaybackErrorHandler"
        private const val TOAST_THROTTLE_MS = 2000L
    }
}
