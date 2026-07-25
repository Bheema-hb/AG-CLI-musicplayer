package com.sonymusic.app.core.resiliency

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BecomingNoisyReceiver @Inject constructor() : BroadcastReceiver() {

    private var onBecomingNoisyCallback: (() -> Unit)? = null
    private var isRegistered = false

    override fun onReceive(context: Context?, intent: Intent?) {
        if (intent?.action == AudioManager.ACTION_AUDIO_BECOMING_NOISY) {
            onBecomingNoisyCallback?.invoke()
        }
    }

    fun register(context: Context, onBecomingNoisy: () -> Unit) {
        if (!isRegistered) {
            this.onBecomingNoisyCallback = onBecomingNoisy
            val filter = IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY)
            context.registerReceiver(this, filter)
            isRegistered = true
        }
    }

    fun unregister(context: Context) {
        if (isRegistered) {
            try {
                context.unregisterReceiver(this)
            } catch (e: IllegalArgumentException) {
                // Receiver not registered
            }
            this.onBecomingNoisyCallback = null
            isRegistered = false
        }
    }
}
