package com.sonymusic.app.presentation.player.visualizer

import kotlinx.coroutines.flow.StateFlow

interface VisualizerEngine {
    val frequencyData: StateFlow<FloatArray>
    fun attachToSession(audioSessionId: Int)
    fun pause()
    fun resume()
    fun release()
}
