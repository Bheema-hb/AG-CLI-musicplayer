package com.sonymusic.app.presentation.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sonymusic.app.presentation.service.MediaControllerManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val mediaControllerManager: MediaControllerManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    init {
        observePlaybackState()
    }

    private fun observePlaybackState() {
        mediaControllerManager.playbackState
            .onEach { playbackState ->
                _uiState.value = _uiState.value.copy(
                    currentSong = playbackState.currentSong,
                    isPlaying = playbackState.isPlaying,
                    currentPlaybackPosition = playbackState.currentPosition,
                    totalDuration = playbackState.duration,
                    errorMessage = playbackState.errorMessage
                )
            }
            .launchIn(viewModelScope)
    }

    fun onIntent(intent: PlayerIntent) {
        when (intent) {
            is PlayerIntent.TogglePlayPause -> {
                if (_uiState.value.isPlaying) {
                    mediaControllerManager.pause()
                } else {
                    mediaControllerManager.play()
                }
            }
            is PlayerIntent.SkipToNext -> {
                mediaControllerManager.skipToNext()
            }
            is PlayerIntent.SkipToPrevious -> {
                mediaControllerManager.skipToPrevious()
            }
            is PlayerIntent.SeekTo -> {
                mediaControllerManager.seekTo(intent.positionMs)
            }
            is PlayerIntent.ToggleFavorite -> {
                _uiState.value = _uiState.value.copy(isFavorite = !_uiState.value.isFavorite)
            }
        }
    }
}
