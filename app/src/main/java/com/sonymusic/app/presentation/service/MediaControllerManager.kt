package com.sonymusic.app.presentation.service

import com.sonymusic.app.domain.model.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

data class MediaPlaybackState(
    val currentSong: Song? = null,
    val isPlaying: Boolean = false,
    val currentPosition: Long = 0L,
    val duration: Long = 0L,
    val errorMessage: String? = null
)

@Singleton
class MediaControllerManager @Inject constructor() {

    private val _playbackState = MutableStateFlow(MediaPlaybackState())
    val playbackState: StateFlow<MediaPlaybackState> = _playbackState.asStateFlow()

    fun updatePlaybackState(state: MediaPlaybackState) {
        _playbackState.value = state
    }

    fun play() {
        _playbackState.value = _playbackState.value.copy(isPlaying = true)
    }

    fun pause() {
        _playbackState.value = _playbackState.value.copy(isPlaying = false)
    }

    fun seekTo(positionMs: Long) {
        _playbackState.value = _playbackState.value.copy(currentPosition = positionMs)
    }

    fun skipToNext() {
        // Skip next engine binding
    }

    fun skipToPrevious() {
        // Skip previous engine binding
    }
}
