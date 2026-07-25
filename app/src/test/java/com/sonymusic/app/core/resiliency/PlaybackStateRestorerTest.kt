package com.sonymusic.app.core.resiliency

import androidx.media3.common.Player
import com.sonymusic.app.core.database.entity.PlaybackStateEntity
import com.sonymusic.app.domain.repository.PlaybackStateRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.kotlin.any

class PlaybackStateRestorerTest {

    private lateinit var repository: PlaybackStateRepository
    private lateinit var player: Player
    private lateinit var restorer: PlaybackStateRestorer

    @Before
    fun setUp() {
        repository = mock(PlaybackStateRepository::class.java)
        player = mock(Player::class.java)
        restorer = PlaybackStateRestorer(repository)
    }

    @Test
    fun testPersistCurrentStateSavesToRepository() = runTest {
        restorer.persistCurrentState(
            songId = "song_123",
            positionMs = 125000L,
            isPlaying = true,
            shuffleMode = true,
            repeatMode = Player.REPEAT_MODE_ALL,
            queueMediaIds = listOf("song_123", "song_124")
        )

        verify(repository).saveState(any())
    }

    @Test
    fun testRestorePlaybackStateReturnsNullWhenNoSavedState() = runTest {
        `when`(repository.getLastState()).thenReturn(null)

        val result = restorer.restorePlaybackState(player)

        assertNull(result)
    }

    @Test
    fun testRestorePlaybackStateLoadsStateAndPausesPlayer() = runTest {
        val savedEntity = PlaybackStateEntity(
            songId = "song_42",
            positionMs = 135000L,
            isPlaying = false,
            shuffleMode = false,
            repeatMode = Player.REPEAT_MODE_OFF,
            queueMediaIds = "song_42,song_43"
        )
        `when`(repository.getLastState()).thenReturn(savedEntity)

        val restored = restorer.restorePlaybackState(player)

        assertEquals("song_42", restored?.songId)
        assertEquals(135000L, restored?.positionMs)
        verify(player).pause()
    }
}
