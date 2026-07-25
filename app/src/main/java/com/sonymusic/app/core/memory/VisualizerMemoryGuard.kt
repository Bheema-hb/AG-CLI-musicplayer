package com.sonymusic.app.core.memory

import android.media.audiofx.Visualizer
import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Guard class for managing native Visualizer allocation, primitive buffer reuse,
 * and explicit lifecycle-safe release to prevent native memory leaks.
 */
@Singleton
class VisualizerMemoryGuard @Inject constructor() {

    companion object {
        private const val TAG = "VisualizerMemoryGuard"
        private const val DEFAULT_BUFFER_SIZE = 128
    }

    @Volatile
    private var nativeVisualizer: Visualizer? = null

    // Reusable primitive byte buffer to eliminate GC allocations during 60 FPS sampling
    private val reusableByteBuffer = ByteArray(DEFAULT_BUFFER_SIZE)
    private val reusableFftBuffer = FloatArray(8)

    @Synchronized
    fun initialize(
        audioSessionId: Int,
        onFftData: (FloatArray) -> Unit
    ): Boolean {
        release() // Ensure any existing instance is cleaned up first

        if (audioSessionId <= 0) return false

        return try {
            val visualizer = Visualizer(audioSessionId).apply {
                captureSize = Visualizer.getCaptureSizeRange()[0].coerceAtLeast(DEFAULT_BUFFER_SIZE)
                setDataCaptureListener(
                    object : Visualizer.OnDataCaptureListener {
                        override fun onWaveFormDataCapture(
                            v: Visualizer?,
                            waveform: ByteArray?,
                            samplingRate: Int
                        ) {
                            // Waveform not used
                        }

                        override fun onFftDataCapture(
                            v: Visualizer?,
                            fft: ByteArray?,
                            samplingRate: Int
                        ) {
                            if (fft == null || fft.isEmpty()) return
                            
                            // Process FFT using pre-allocated reusable arrays
                            processFftToBands(fft, reusableFftBuffer)
                            onFftData(reusableFftBuffer)
                        }
                    },
                    Visualizer.getMaxCaptureRate() / 2,
                    false,
                    true
                )
                enabled = true
            }
            nativeVisualizer = visualizer
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize native Visualizer: ${e.message}", e)
            release()
            false
        }
    }

    @Synchronized
    fun release() {
        nativeVisualizer?.let { vis ->
            runCatching {
                vis.enabled = false
                vis.setDataCaptureListener(null, 0, false, false)
                vis.release()
            }.onFailure { e ->
                Log.w(TAG, "Error releasing native Visualizer: ${e.message}")
            }
        }
        nativeVisualizer = null
    }

    fun isInitialized(): Boolean = nativeVisualizer != null

    fun processFftToBands(fft: ByteArray, outBands: FloatArray) {
        val numBands = outBands.size
        val chunkSize = (fft.size / 2) / numBands

        for (i in 0 until numBands) {
            var magnitudeSum = 0f
            val startIndex = i * chunkSize * 2
            val endIndex = (startIndex + chunkSize * 2).coerceAtMost(fft.size - 1)

            var count = 0
            var j = startIndex
            while (j < endIndex - 1) {
                val r = fft[j].toFloat()
                val img = fft[j + 1].toFloat()
                magnitudeSum += kotlin.math.sqrt(r * r + img * img)
                count++
                j += 2
            }

            val avgMagnitude = if (count > 0) magnitudeSum / count else 0f
            outBands[i] = (avgMagnitude / 128f).coerceIn(0.1f, 1.0f)
        }
    }
}
