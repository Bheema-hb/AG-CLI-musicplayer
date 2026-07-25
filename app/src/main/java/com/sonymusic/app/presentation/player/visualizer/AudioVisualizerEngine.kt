package com.sonymusic.app.presentation.player.visualizer

import android.media.audiofx.Visualizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sin
import kotlin.math.sqrt

@Singleton
class AudioVisualizerEngine @Inject constructor() : VisualizerEngine {

    private var visualizer: Visualizer? = null
    private val _frequencyData = MutableStateFlow(FloatArray(BAR_COUNT) { RESTING_AMPLITUDE })
    override val frequencyData: StateFlow<FloatArray> = _frequencyData.asStateFlow()

    private var isSimulatedMode = false

    override fun attachToSession(audioSessionId: Int) {
        release()
        if (audioSessionId == 0 || audioSessionId == -1) {
            startSimulatedFallback()
            return
        }

        try {
            visualizer = Visualizer(audioSessionId).apply {
                captureSize = Visualizer.getCaptureSizeRange()[0] // Lowest latency block size
                setDataCaptureListener(
                    object : Visualizer.OnDataCaptureListener {
                        override fun onWaveFormDataCapture(
                            v: Visualizer?,
                            waveform: ByteArray?,
                            samplingRate: Int
                        ) {}

                        override fun onFftDataCapture(
                            v: Visualizer?,
                            fft: ByteArray?,
                            samplingRate: Int
                        ) {
                            if (fft != null && !isSimulatedMode) {
                                processFftData(fft)
                            }
                        }
                    },
                    Visualizer.getMaxCaptureRate() / 2,
                    false,
                    true
                )
                enabled = true
            }
            isSimulatedMode = false
        } catch (e: Exception) {
            startSimulatedFallback()
        }
    }

    private fun processFftData(fft: ByteArray) {
        val magnitudes = FloatArray(BAR_COUNT)
        val binSize = (fft.size / 2) / BAR_COUNT

        for (i in 0 until BAR_COUNT) {
            var sumMagnitude = 0f
            val startBin = i * binSize
            val endBin = (i + 1) * binSize

            var count = 0
            for (j in startBin until endBin) {
                val rIdx = j * 2
                val iIdx = j * 2 + 1
                if (rIdx < fft.size && iIdx < fft.size) {
                    val r = fft[rIdx].toFloat()
                    val im = fft[iIdx].toFloat()
                    val mag = sqrt(r * r + im * im)
                    sumMagnitude += mag
                    count++
                }
            }

            val avgMagnitude = if (count > 0) sumMagnitude / count else 0f
            val normalized = (avgMagnitude / MAX_FFT_MAGNITUDE).coerceIn(RESTING_AMPLITUDE, MAX_AMPLITUDE)

            // Temporal smoothing with previous value
            val prev = _frequencyData.value[i]
            magnitudes[i] = prev * SMOOTHING_FACTOR + normalized * (1f - SMOOTHING_FACTOR)
        }

        _frequencyData.value = magnitudes
    }

    override fun pause() {
        try {
            visualizer?.enabled = false
        } catch (e: Exception) {
            // Guard against driver exception on pause
        }
        _frequencyData.value = FloatArray(BAR_COUNT) { RESTING_AMPLITUDE }
    }

    override fun resume() {
        try {
            if (visualizer != null && !isSimulatedMode) {
                visualizer?.enabled = true
            } else {
                startSimulatedFallback()
            }
        } catch (e: Exception) {
            startSimulatedFallback()
        }
    }

    override fun release() {
        try {
            visualizer?.enabled = false
            visualizer?.release()
        } catch (e: Exception) {
            // Guard against native release exceptions
        } finally {
            visualizer = null
            _frequencyData.value = FloatArray(BAR_COUNT) { RESTING_AMPLITUDE }
        }
    }

    private fun startSimulatedFallback() {
        isSimulatedMode = true
        val currentTime = System.currentTimeMillis()
        val simulated = FloatArray(BAR_COUNT) { i ->
            (RESTING_AMPLITUDE + 0.4f * (sin(currentTime / 200.0 + i) + 1.0f) / 2.0f).toFloat().coerceIn(RESTING_AMPLITUDE, MAX_AMPLITUDE)
        }
        _frequencyData.value = simulated
    }

    companion object {
        const val BAR_COUNT = 8
        const val RESTING_AMPLITUDE = 0.1f
        const val MAX_AMPLITUDE = 1.0f
        const val MAX_FFT_MAGNITUDE = 128f
        const val SMOOTHING_FACTOR = 0.3f
    }
}
