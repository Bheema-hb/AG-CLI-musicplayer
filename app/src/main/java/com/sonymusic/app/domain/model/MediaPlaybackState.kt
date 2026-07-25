package com.sonymusic.app.domain.model

data class MediaPlaybackState(
    val currentSong: Song? = null,
    val isPlaying: Boolean = false,
    val currentPosition: Long = 0L,
    val duration: Long = 0L,
    val playbackState: Int = STATE_IDLE,
    val isShuffleModeEnabled: Boolean = false,
    val isRepeatModeEnabled: Boolean = false,
    val errorMessage: String? = null
) {
    companion object {
        const val STATE_IDLE = 1
        const val STATE_BUFFERING = 2
        const val STATE_READY = 3
        const val STATE_ENDED = 4
    }
}
