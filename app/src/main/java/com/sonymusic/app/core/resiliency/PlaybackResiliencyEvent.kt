package com.sonymusic.app.core.resiliency

/**
 * Domain sealed interface representing system interrupts, audio focus states,
 * playback errors, permission revocations, and visualizer driver fallback events.
 */
sealed interface PlaybackResiliencyEvent {
    data class AudioFocusChanged(val focusState: FocusState) : PlaybackResiliencyEvent
    object AudioBecomingNoisy : PlaybackResiliencyEvent
    data class PlaybackError(
        val errorCode: Int,
        val errorMessage: String,
        val mediaId: String?,
        val autoSkipped: Boolean
    ) : PlaybackResiliencyEvent
    data class PermissionRevoked(val missingPermission: String) : PlaybackResiliencyEvent
    data class VisualizerFallbackTriggered(val reason: String) : PlaybackResiliencyEvent
}

enum class FocusState {
    GAINED,
    LOST_TRANSIENT,
    LOST_TRANSIENT_CAN_DUCK,
    LOST_PERMANENTLY
}
