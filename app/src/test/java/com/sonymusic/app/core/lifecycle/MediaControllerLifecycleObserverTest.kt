package com.sonymusic.app.core.lifecycle

import androidx.lifecycle.LifecycleOwner
import androidx.media3.session.MediaController
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class MediaControllerLifecycleObserverTest {

    private lateinit var observer: MediaControllerLifecycleObserver
    private lateinit var mockMediaController: MediaController
    private lateinit var mockLifecycleOwner: LifecycleOwner

    @Before
    fun setUp() {
        observer = MediaControllerLifecycleObserver()
        mockMediaController = mock(MediaController::class.java)
        mockLifecycleOwner = mock(LifecycleOwner::class.java)
    }

    @Test
    fun `bindController binds media controller instance`() {
        observer.bindController(mockMediaController)
        assertTrue(observer.isControllerBound())
    }

    @Test
    fun `onStop releases bound controller and triggers callback`() {
        var releaseCallbackExecuted = false
        observer.bindController(mockMediaController) {
            releaseCallbackExecuted = true
        }

        observer.onStop(mockLifecycleOwner)

        verify(mockMediaController).release()
        assertFalse(observer.isControllerBound())
        assertTrue(releaseCallbackExecuted)
    }

    @Test
    fun `onDestroy releases bound controller`() {
        observer.bindController(mockMediaController)
        observer.onDestroy(mockLifecycleOwner)

        verify(mockMediaController).release()
        assertFalse(observer.isControllerBound())
    }
}
