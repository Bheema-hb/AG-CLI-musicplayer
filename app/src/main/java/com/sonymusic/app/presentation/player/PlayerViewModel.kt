package com.sonymusic.app.presentation.player

import androidx.lifecycle.viewModelScope
import com.sonymusic.app.core.base.BaseViewModel
import com.sonymusic.app.presentation.player.visualizer.VisualizerEngine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val visualizerEngine: VisualizerEngine
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            visualizerEngine.frequencyData.collect { fft ->
                _uiState.update { currentState ->
                    currentState.copy(fftData = fft)
                }
            }
        }
    }

    fun onAudioSessionReady(audioSessionId: Int) {
        visualizerEngine.attachToSession(audioSessionId)
    }

    fun onPlaybackStateChanged(isPlaying: Boolean) {
        _uiState.update { it.copy(isPlaying = isPlaying) }
        if (isPlaying) {
            visualizerEngine.resume()
        } else {
            visualizerEngine.pause()
        }
    }

    fun releaseVisualizer() {
        visualizerEngine.release()
    }

    override fun onCleared() {
        super.onCleared()
        visualizerEngine.release()
    }
}
