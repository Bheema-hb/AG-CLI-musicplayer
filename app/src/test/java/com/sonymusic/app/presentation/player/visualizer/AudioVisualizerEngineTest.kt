package com.sonymusic.app.presentation.player.visualizer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AudioVisualizerEngineTest {

    private lateinit var simulatedVisualizerEngine: SimulatedVisualizerEngine
    private lateinit var audioVisualizerEngine: AudioVisualizerEngine

    @Before
    fun setUp() {
        simulatedVisualizerEngine = SimulatedVisualizerEngine()
        audioVisualizerEngine = AudioVisualizerEngine(simulatedVisualizerEngine)
    }

    @Test
    fun testSimulatedVisualizerGeneratesEightBars() {
        val waveform = simulatedVisualizerEngine.generateWaveform()
        assertEquals(8, waveform.size)
        for (bar in waveform) {
            assertTrue(bar in 0.0f..1.0f)
        }
    }

    @Test
    fun testInvalidAudioSessionIdTriggersFallback() {
        var fallbackReason: String? = null
        audioVisualizerEngine.setOnFallbackListener { event ->
            fallbackReason = event.reason
        }

        val success = audioVisualizerEngine.attachToAudioSession(-1)

        assertTrue(audioVisualizerEngine.isFallbackActive)
        assertEquals(false, success)
        assertTrue(fallbackReason?.contains("Invalid audioSessionId") == true)
    }

    @Test
    fun testFallbackReturnsSimulatedData() {
        audioVisualizerEngine.triggerFallback("Test fallback")
        val data = audioVisualizerEngine.getVisualizerData()
        assertEquals(8, data.size)
    }
}
