package com.sonymusic.app.presentation.player.visualizer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AudioVisualizerEngineTest {

    private lateinit var engine: AudioVisualizerEngine

    @Before
    fun setUp() {
        engine = AudioVisualizerEngine()
    }

    @Test
    fun `initial frequency data contains 8 resting amplitude bands`() {
        val data = engine.frequencyData.value
        assertEquals(8, data.size)
        data.forEach { amplitude ->
            assertEquals(0.1f, amplitude, 0.001f)
        }
    }

    @Test
    fun `attachToSession with invalid session ID triggers fallback frequency data`() {
        engine.attachToSession(-1)
        val data = engine.frequencyData.value
        assertEquals(8, data.size)
        data.forEach { amplitude ->
            assertTrue(amplitude in 0.1f..1.0f)
        }
    }

    @Test
    fun `attachToSession with zero session ID triggers fallback frequency data`() {
        engine.attachToSession(0)
        val data = engine.frequencyData.value
        assertEquals(8, data.size)
        data.forEach { amplitude ->
            assertTrue(amplitude in 0.1f..1.0f)
        }
    }

    @Test
    fun `pause resets frequency data to resting state`() {
        engine.attachToSession(0) // Activates simulated mode
        engine.pause()
        val data = engine.frequencyData.value
        assertEquals(8, data.size)
        data.forEach { amplitude ->
            assertEquals(0.1f, amplitude, 0.001f)
        }
    }

    @Test
    fun `release resets frequency data and clears engine state`() {
        engine.attachToSession(0)
        engine.release()
        val data = engine.frequencyData.value
        assertEquals(8, data.size)
        data.forEach { amplitude ->
            assertEquals(0.1f, amplitude, 0.001f)
        }
    }
}
