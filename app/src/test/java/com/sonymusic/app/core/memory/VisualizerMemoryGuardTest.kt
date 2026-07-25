package com.sonymusic.app.core.memory

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

class VisualizerMemoryGuardTest {

    private lateinit var visualizerGuard: VisualizerMemoryGuard

    @Before
    fun setUp() {
        visualizerGuard = VisualizerMemoryGuard()
    }

    @Test
    fun `initialize returns false when audioSessionId is invalid`() {
        val result = visualizerGuard.initialize(0) {}
        assertFalse(result)
        assertFalse(visualizerGuard.isInitialized())
    }

    @Test
    fun `processFftToBands processes raw FFT byte array into float bands`() {
        val fftData = ByteArray(64) { (it * 2).toByte() }
        val outBands = FloatArray(8)

        visualizerGuard.processFftToBands(fftData, outBands)

        // Verify outBands contains non-zero float values bounded between 0.1 and 1.0
        for (band in outBands) {
            assert(band in 0.1f..1.0f)
        }
    }

    @Test
    fun `release clears state safely`() {
        visualizerGuard.release()
        assertFalse(visualizerGuard.isInitialized())
    }
}
