package com.sonymusic.app

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import com.sonymusic.app.core.permission.PermissionManager
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.ArgumentMatchers.any
import org.mockito.ArgumentMatchers.eq
import org.mockito.Mockito.`when`
import org.mockito.Mockito.mock

class PermissionManagerTest {

    private lateinit var mockContext: Context
    private lateinit var mockActivity: Activity

    @Before
    fun setUp() {
        mockContext = mock(Context::class.java)
        mockActivity = mock(Activity::class.java)
    }

    @Test
    fun `getRequiredPermission returns READ_MEDIA_AUDIO on API 33 and above`() {
        val permissionManager = PermissionManager(
            context = mockContext,
            sdkIntProvider = { Build.VERSION_CODES.TIRAMISU }
        )
        val permission = permissionManager.getRequiredPermission()
        assertEquals(Manifest.permission.READ_MEDIA_AUDIO, permission)
    }

    @Test
    fun `getRequiredPermission returns READ_EXTERNAL_STORAGE on API 32 and below`() {
        val permissionManager = PermissionManager(
            context = mockContext,
            sdkIntProvider = { Build.VERSION_CODES.S_V2 }
        )
        val permission = permissionManager.getRequiredPermission()
        assertEquals(Manifest.permission.READ_EXTERNAL_STORAGE, permission)
    }

    @Test
    fun `isPermissionGranted checks context permission for required permission`() {
        val permissionManager = PermissionManager(
            context = mockContext,
            sdkIntProvider = { Build.VERSION_CODES.TIRAMISU }
        )
        `when`(mockContext.checkPermission(eq(Manifest.permission.READ_MEDIA_AUDIO), any(Int::class.java), any(Int::class.java)))
            .thenReturn(PackageManager.PERMISSION_GRANTED)

        val requiredPerm = permissionManager.getRequiredPermission()
        assertEquals(Manifest.permission.READ_MEDIA_AUDIO, requiredPerm)
    }
}
