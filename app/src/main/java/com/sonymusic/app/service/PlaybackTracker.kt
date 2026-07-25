package com.sonymusic.app.service

import androidx.media3.session.MediaController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class PlaybackTracker(
    private val scope: CoroutineScope,
    private val onProgressUpdated: (position: Long, duration: Long) -> Unit
) {
    private var pollingJob: Job? = null

    fun startPolling(controller: MediaController) {
        stopPolling()
        pollingJob = scope.launch {
            while (isActive) {
                if (controller.isPlaying) {
                    val currentPos = controller.currentPosition.coerceAtLeast(0L)
                    val duration = controller.duration.coerceAtLeast(0L)
                    onProgressUpdated(currentPos, duration)
                }
                delay(250L) // 4 times per second polling
            }
        }
    }

    fun stopPolling() {
        pollingJob?.cancel()
        pollingJob = null
    }

    fun isPolling(): Boolean = pollingJob?.isActive == true
}
