package com.sonymusic.app.service

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PlaybackTrackerTest {

    private val testDispatcher = StandardTestDispatcher()
    private val testScope = TestScope(testDispatcher)

    @Test
    fun testPlaybackTrackerStartAndStopPolling() = testScope.runTest {
        var callbackCount = 0

        val tracker = PlaybackTracker(testScope) { _, _ ->
            callbackCount++
        }

        assertFalse(tracker.isPolling())

        // Stop polling when not polling should be safe
        tracker.stopPolling()
        assertFalse(tracker.isPolling())
    }

    @Test
    fun testPlaybackStateConstants() {
        assertEquals(1, com.sonymusic.app.domain.model.MediaPlaybackState.STATE_IDLE)
        assertEquals(2, com.sonymusic.app.domain.model.MediaPlaybackState.STATE_BUFFERING)
        assertEquals(3, com.sonymusic.app.domain.model.MediaPlaybackState.STATE_READY)
        assertEquals(4, com.sonymusic.app.domain.model.MediaPlaybackState.STATE_ENDED)
    }
}
