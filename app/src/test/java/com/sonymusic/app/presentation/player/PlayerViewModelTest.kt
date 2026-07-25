package com.sonymusic.app.presentation.player

import com.sonymusic.app.domain.model.Song
import com.sonymusic.app.presentation.service.MediaControllerManager
import com.sonymusic.app.presentation.service.MediaPlaybackState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PlayerViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mediaControllerManager: MediaControllerManager
    private lateinit var viewModel: PlayerViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        mediaControllerManager = MediaControllerManager()
        viewModel = PlayerViewModel(mediaControllerManager)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun observePlaybackState_updatesUiState() = runTest {
        val testSong = Song(
            id = 1L,
            title = "Hotel California",
            artist = "Eagles",
            duration = 210000L
        )

        mediaControllerManager.updatePlaybackState(
            MediaPlaybackState(
                currentSong = testSong,
                isPlaying = true,
                currentPosition = 45000L,
                duration = 210000L
            )
        )

        testDispatcher.scheduler.advanceUntilIdle()

        val uiState = viewModel.uiState.value
        assertEquals("Hotel California", uiState.currentSong?.title)
        assertEquals("Eagles", uiState.currentSong?.artist)
        assertTrue(uiState.isPlaying)
        assertEquals(45000L, uiState.currentPlaybackPosition)
        assertEquals(210000L, uiState.totalDuration)
    }

    @Test
    fun togglePlayPause_togglesPlayback() = runTest {
        mediaControllerManager.updatePlaybackState(
            MediaPlaybackState(isPlaying = false)
        )
        testDispatcher.scheduler.advanceUntilIdle()

        viewModel.onIntent(PlayerIntent.TogglePlayPause)
        testDispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.isPlaying)

        viewModel.onIntent(PlayerIntent.TogglePlayPause)
        testDispatcher.scheduler.advanceUntilIdle()

        assertFalse(viewModel.uiState.value.isPlaying)
    }

    @Test
    fun toggleFavorite_togglesFavoriteState() = runTest {
        assertFalse(viewModel.uiState.value.isFavorite)

        viewModel.onIntent(PlayerIntent.ToggleFavorite)
        assertTrue(viewModel.uiState.value.isFavorite)

        viewModel.onIntent(PlayerIntent.ToggleFavorite)
        assertFalse(viewModel.uiState.value.isFavorite)
    }

    @Test
    fun seekTo_updatesPlaybackPosition() = runTest {
        viewModel.onIntent(PlayerIntent.SeekTo(120000L))
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(120000L, viewModel.uiState.value.currentPlaybackPosition)
    }
}
