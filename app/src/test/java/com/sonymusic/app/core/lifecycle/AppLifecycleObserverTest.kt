package com.sonymusic.app.core.lifecycle

import androidx.lifecycle.LifecycleOwner
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock

class AppLifecycleObserverTest {

    private lateinit var observer: AppLifecycleObserver
    private lateinit var mockLifecycleOwner: LifecycleOwner

    @Before
    fun setUp() {
        observer = AppLifecycleObserver()
        mockLifecycleOwner = mock(LifecycleOwner::class.java)
    }

    @Test
    fun `onStart updates isForeground to true`() {
        assertFalse(observer.isForeground.value)
        observer.onStart(mockLifecycleOwner)
        assertTrue(observer.isForeground.value)
    }

    @Test
    fun `onStop updates isForeground to false and executes cleanup callbacks`() {
        observer.onStart(mockLifecycleOwner)
        assertTrue(observer.isForeground.value)

        var cleanupExecuted = false
        observer.registerCleanupOnStop {
            cleanupExecuted = true
        }

        observer.onStop(mockLifecycleOwner)
        assertFalse(observer.isForeground.value)
        assertTrue(cleanupExecuted)
    }

    @Test
    fun `onDestroy updates isForeground to false and clears cleanups`() {
        observer.onStart(mockLifecycleOwner)

        var cleanupExecuted = false
        observer.registerCleanupOnStop {
            cleanupExecuted = true
        }

        observer.onDestroy(mockLifecycleOwner)
        assertFalse(observer.isForeground.value)
        assertTrue(cleanupExecuted)
    }
}
