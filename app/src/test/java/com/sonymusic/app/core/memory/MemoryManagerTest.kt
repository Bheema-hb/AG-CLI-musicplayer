package com.sonymusic.app.core.memory

import android.content.ComponentCallbacks2
import android.content.Context
import coil.ImageLoader
import coil.memory.MemoryCache
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`

class MemoryManagerTest {

    private lateinit var mockContext: Context
    private lateinit var mockImageLoader: ImageLoader
    private lateinit var mockMemoryCache: MemoryCache
    private lateinit var memoryManager: MemoryManager

    @Before
    fun setUp() {
        mockContext = mock(Context::class.java)
        mockImageLoader = mock(ImageLoader::class.java)
        mockMemoryCache = mock(MemoryCache::class.java)

        `when`(mockImageLoader.memoryCache).thenReturn(mockMemoryCache)
        memoryManager = MemoryManager(mockContext, mockImageLoader)
    }

    @Test
    fun `onTrimMemory TRIM_MEMORY_RUNNING_CRITICAL clears memory cache`() {
        memoryManager.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL)
        verify(mockMemoryCache).clear()
    }

    @Test
    fun `onTrimMemory TRIM_MEMORY_MODERATE trims memory cache`() {
        memoryManager.onTrimMemory(ComponentCallbacks2.TRIM_MEMORY_MODERATE)
        verify(mockMemoryCache).trimMemory(ComponentCallbacks2.TRIM_MEMORY_MODERATE)
    }

    @Test
    fun `registerCallbacks calls context registerComponentCallbacks`() {
        memoryManager.registerCallbacks()
        verify(mockContext).registerComponentCallbacks(memoryManager)
    }

    @Test
    fun `unregisterCallbacks calls context unregisterComponentCallbacks`() {
        memoryManager.unregisterCallbacks()
        verify(mockContext).unregisterComponentCallbacks(memoryManager)
    }
}
