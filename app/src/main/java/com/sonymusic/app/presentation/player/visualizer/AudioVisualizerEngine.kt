package com.sonymusic.app.presentation.player.visualizer

import android.media.audiofx.Visualizer
import android.util.Log
import com.sonymusic.app.core.resiliency.PlaybackResiliencyEvent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioVisualizerEngine @Inject constructor(
    private val simulatedVisualizerEngine: SimulatedVisualizerEngine
) {

    private var visualizer: Visualizer? = null
    var isFallbackActive: Boolean = false
        private set

    private var onFallbackListener: ((PlaybackResiliencyEvent.VisualizerFallbackTriggered) -> Unit)? = null

    fun setOnFallbackListener(listener: ((PlaybackResiliencyEvent.VisualizerFallbackTriggered) -> Unit)?) {
        this.onFallbackListener = listener
    }

    fun attachToAudioSession(audioSessionId: Int): Boolean {
        if (audioSessionId <= 0) {
            triggerFallback("Invalid audioSessionId: $audioSessionId")
            return false
        }

        return try {
            release()
            val vis = Visualizer(audioSessionId)
            vis.enabled = false
            vis.captureSize = Visualizer.getCaptureSizeRange()[1]
            vis.enabled = true
            visualizer = vis
            isFallbackActive = false
            true
        } catch (e: Exception) {
            when (e) {
                is RuntimeException,
                is UnsupportedOperationException,
                is IllegalArgumentException -> {
                    Log.w(TAG, "Native Visualizer attachment failed: ${e.message}. Activating simulated fallback.", e)
                    triggerFallback(e.message ?: "Native Visualizer initialization exception")
                    false
                }
                else -> throw e
            }
        }
    }

    fun triggerFallback(reason: String) {
        isFallbackActive = true
        release()
        onFallbackListener?.invoke(
            PlaybackResiliencyEvent.VisualizerFallbackTriggered(reason)
        )
    }

    fun getVisualizerData(): FloatArray {
        if (isFallbackActive || visualizer == null) {
            return simulatedVisualizerEngine.generateWaveform()
        }

        return try {
            val fft = ByteArray(8)
            val result = visualizer?.getFft(fft)
            if (result == Visualizer.SUCCESS) {
                FloatArray(8) { i ->
                    val raw = fft[i].toInt()
                    (Math.abs(raw) / 128.0f).coerceIn(0.0f, 1.0f)
                }
            } else {
                simulatedVisualizerEngine.generateWaveform()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching native FFT data, switching to fallback", e)
            triggerFallback("FFT capture exception: ${e.message}")
            simulatedVisualizerEngine.generateWaveform()
        }
    }

    fun release() {
        try {
            visualizer?.enabled = false
            visualizer?.release()
        } catch (e: Exception) {
            Log.w(TAG, "Error releasing Visualizer", e)
        } finally {
            visualizer = null
        }
    }

    companion object {
        private const val TAG = "AudioVisualizerEngine"
    }
}
