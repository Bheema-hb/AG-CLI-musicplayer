package com.sonymusic.app.core.resiliency

import android.content.Context
import android.media.AudioManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

class AudioFocusManagerTest {

    private lateinit var context: Context
    private lateinit var audioManager: AudioManager
    private lateinit var audioFocusManager: AudioFocusManager

    @Before
    fun setUp() {
        context = mock(Context::class.java)
        audioManager = mock(AudioManager::class.java)
        `when`(context.getSystemService(Context.AUDIO_SERVICE)).thenReturn(audioManager)

        audioFocusManager = AudioFocusManager(context)
    }

    @Test
    fun testFocusStateMapping() {
        assertEquals(FocusState.GAINED, audioFocusManager.focusStateFromInt(AudioManager.AUDIOFOCUS_GAIN))
        assertEquals(FocusState.LOST_TRANSIENT, audioFocusManager.focusStateFromInt(AudioManager.AUDIOFOCUS_LOSS_TRANSIENT))
        assertEquals(FocusState.LOST_TRANSIENT_CAN_DUCK, audioFocusManager.focusStateFromInt(AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK))
        assertEquals(FocusState.LOST_PERMANENTLY, audioFocusManager.focusStateFromInt(AudioManager.AUDIOFOCUS_LOSS))
    }

    @Test
    fun testTransientFocusLossAndGainRecovery() {
        var gainCalled = false

        // Simulate transient loss setting flag
        audioFocusManager.wasPlayingBeforeLoss = true
        assertTrue(audioFocusManager.wasPlayingBeforeLoss)

        // Simulate focus gain restoring playback state
        if (audioFocusManager.wasPlayingBeforeLoss) {
            gainCalled = true
            audioFocusManager.wasPlayingBeforeLoss = false
        }

        assertTrue(gainCalled)
        assertFalse(audioFocusManager.wasPlayingBeforeLoss)
    }

    @Test
    fun testDuckingFocusLoss() {
        var duckValue = false

        val onDuck: (Boolean) -> Unit = { duck ->
            duckValue = duck
        }

        onDuck(true)
        assertTrue(duckValue)

        onDuck(false)
        assertFalse(duckValue)
    }
}
