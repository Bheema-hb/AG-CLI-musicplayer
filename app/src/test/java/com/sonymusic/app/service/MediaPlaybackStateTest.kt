package com.sonymusic.app.service

import com.sonymusic.app.domain.model.MediaPlaybackState
import com.sonymusic.app.domain.model.Song
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MediaPlaybackStateTest {

    @Test
    fun testMediaPlaybackStateDefaults() {
        val state = MediaPlaybackState()
        assertNull(state.currentSong)
        assertFalse(state.isPlaying)
        assertEquals(0L, state.currentPosition)
        assertEquals(0L, state.duration)
        assertEquals(MediaPlaybackState.STATE_IDLE, state.playbackState)
        assertFalse(state.isShuffleModeEnabled)
        assertFalse(state.isRepeatModeEnabled)
        assertNull(state.errorMessage)
    }

    @Test
    fun testMediaPlaybackStateCopy() {
        val song = Song(
            id = 1L,
            title = "Hotel California",
            artist = "Eagles",
            album = "Hotel California",
            durationMs = 390000L,
            contentUriString = "content://media/external/audio/media/1"
        )
        val state = MediaPlaybackState(
            currentSong = song,
            isPlaying = true,
            currentPosition = 15000L,
            duration = 390000L,
            playbackState = MediaPlaybackState.STATE_READY
        )

        assertTrue(state.isPlaying)
        assertEquals(song, state.currentSong)
        assertEquals(15000L, state.currentPosition)
        assertEquals(390000L, state.duration)
        assertEquals(MediaPlaybackState.STATE_READY, state.playbackState)

        val updatedState = state.copy(currentPosition = 30000L)
        assertEquals(30000L, updatedState.currentPosition)
        assertEquals(song, updatedState.currentSong)
    }
}
