package com.sonymusic.app.core.resiliency

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.os.Build
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioFocusManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private var focusRequest: AudioFocusRequest? = null

    var wasPlayingBeforeLoss: Boolean = false
        internal set

    fun requestAudioFocus(
        onGain: () -> Unit,
        onPause: () -> Unit,
        onDuck: (Boolean) -> Unit
    ): Boolean {
        val am = audioManager ?: return false

        val listener = AudioManager.OnAudioFocusChangeListener { focusChange ->
            when (focusStateFromInt(focusChange)) {
                FocusState.GAINED -> {
                    onDuck(false)
                    if (wasPlayingBeforeLoss) {
                        onGain()
                        wasPlayingBeforeLoss = false
                    }
                }
                FocusState.LOST_TRANSIENT -> {
                    wasPlayingBeforeLoss = true
                    onPause()
                }
                FocusState.LOST_TRANSIENT_CAN_DUCK -> {
                    onDuck(true)
                }
                FocusState.LOST_PERMANENTLY -> {
                    wasPlayingBeforeLoss = false
                    onPause()
                }
            }
        }

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val attr = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()
            val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                .setAudioAttributes(attr)
                .setAcceptsDelayedFocusGain(true)
                .setOnAudioFocusChangeListener(listener)
                .build()
            focusRequest = req
            am.requestAudioFocus(req) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        } else {
            @Suppress("DEPRECATION")
            am.requestAudioFocus(
                listener,
                AudioManager.STREAM_MUSIC,
                AudioManager.AUDIOFOCUS_GAIN
            ) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        }
    }

    fun abandonAudioFocus() {
        val am = audioManager ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            focusRequest?.let { am.abandonAudioFocusRequest(it) }
            focusRequest = null
        }
    }

    internal fun focusStateFromInt(focusChange: Int): FocusState = when (focusChange) {
        AudioManager.AUDIOFOCUS_GAIN -> FocusState.GAINED
        AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> FocusState.LOST_TRANSIENT
        AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> FocusState.LOST_TRANSIENT_CAN_DUCK
        else -> FocusState.LOST_PERMANENTLY
    }
}
