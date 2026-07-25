package com.sonymusic.app.core.resiliency

import android.content.Context
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`

class PlaybackErrorHandlerTest {

    private lateinit var context: Context
    private lateinit var player: Player
    private lateinit var playbackErrorHandler: PlaybackErrorHandler

    @Before
    fun setUp() {
        context = mock(Context::class.java)
        player = mock(Player::class.java)
        playbackErrorHandler = PlaybackErrorHandler(context)
    }

    @Test
    fun testCorruptedTrackAutoSkipWhenNextItemExists() {
        `when`(player.hasNextMediaItem()).thenReturn(true)

        playbackErrorHandler.handleCorruptedTrackAutoSkip(player)

        verify(player).seekToNextMediaItem()
        verify(player).prepare()
        verify(player).play()
        verify(player, never()).pause()
    }

    @Test
    fun testCorruptedTrackAutoSkipWhenNoNextItemExists() {
        `when`(player.hasNextMediaItem()).thenReturn(false)

        playbackErrorHandler.handleCorruptedTrackAutoSkip(player)

        verify(player, never()).seekToNextMediaItem()
        verify(player).pause()
    }

    @Test
    fun testOnErrorEventListenerEmitted() {
        var receivedEvent: PlaybackResiliencyEvent.PlaybackError? = null
        playbackErrorHandler.setOnErrorEventListener { error ->
            receivedEvent = error
        }

        val exception = mock(PlaybackException::class.java)

        playbackErrorHandler.onPlayerError(exception)

        assertNotNull(receivedEvent)
        assertEquals(0, receivedEvent?.errorCode)
        assertTrue(receivedEvent?.autoSkipped == true)
    }
}
