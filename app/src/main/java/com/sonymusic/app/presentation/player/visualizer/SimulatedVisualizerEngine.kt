package com.sonymusic.app.presentation.player.visualizer

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sin

@Singleton
class SimulatedVisualizerEngine @Inject constructor() {

    private var timeStep = 0.0

    /**
     * Generates a synthetic 8-bar FFT amplitude array [FloatArray(8)]
     * using smooth sine wave oscillations.
     */
    fun generateWaveform(): FloatArray {
        timeStep += 0.15
        val amplitudes = FloatArray(BAR_COUNT)
        for (i in 0 until BAR_COUNT) {
            val wave = sin(timeStep + (i * 0.5))
            // Normalize sine wave (-1..1) to [0.1..1.0] range
            amplitudes[i] = ((wave + 1.0) / 2.0 * 0.9 + 0.1).toFloat()
        }
        return amplitudes
    }

    companion object {
        const val BAR_COUNT = 8
    }
}
