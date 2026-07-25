package com.sonymusic.app

import android.app.Activity
import com.sonymusic.app.presentation.permission.PermissionUiState
import com.sonymusic.app.presentation.permission.PermissionViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock

@OptIn(ExperimentalCoroutinesApi::class)
class PermissionViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var fakePermissionManager: FakePermissionManager
    private lateinit var viewModel: PermissionViewModel
    private lateinit var mockActivity: Activity

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakePermissionManager = FakePermissionManager()
        viewModel = PermissionViewModel(fakePermissionManager)
        mockActivity = mock(Activity::class.java)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `evaluatePermission when granted sets state to Granted`() = runTest {
        fakePermissionManager.isGranted = true

        viewModel.evaluatePermission(mockActivity)
        testScheduler.advanceUntilIdle()

        assertEquals(PermissionUiState.Granted, viewModel.uiState.value)
    }

    @Test
    fun `evaluatePermission when not granted and rationale true sets ShowRationale`() = runTest {
        fakePermissionManager.isGranted = false
        fakePermissionManager.shouldShowRationaleValue = true
        fakePermissionManager.requiredPermissionValue = "android.permission.READ_MEDIA_AUDIO"

        viewModel.evaluatePermission(mockActivity)
        testScheduler.advanceUntilIdle()

        assertEquals(
            PermissionUiState.ShowRationale("android.permission.READ_MEDIA_AUDIO"),
            viewModel.uiState.value
        )
    }

    @Test
    fun `evaluatePermission when not granted and rationale false sets PermanentlyDenied`() = runTest {
        fakePermissionManager.isGranted = false
        fakePermissionManager.shouldShowRationaleValue = false
        fakePermissionManager.requiredPermissionValue = "android.permission.READ_MEDIA_AUDIO"

        viewModel.evaluatePermission(mockActivity)
        testScheduler.advanceUntilIdle()

        assertEquals(
            PermissionUiState.PermanentlyDenied("android.permission.READ_MEDIA_AUDIO"),
            viewModel.uiState.value
        )
    }

    @Test
    fun `onPermissionResult when granted sets state to Granted`() {
        fakePermissionManager.isGranted = true

        viewModel.onPermissionResult(true, mockActivity)

        assertEquals(PermissionUiState.Granted, viewModel.uiState.value)
    }

    @Test
    fun `onPermissionResult when denied with rationale sets ShowRationale`() {
        fakePermissionManager.isGranted = false
        fakePermissionManager.shouldShowRationaleValue = true
        fakePermissionManager.requiredPermissionValue = "android.permission.READ_MEDIA_AUDIO"

        viewModel.onPermissionResult(false, mockActivity)

        assertEquals(
            PermissionUiState.ShowRationale("android.permission.READ_MEDIA_AUDIO"),
            viewModel.uiState.value
        )
    }

    @Test
    fun `onPermissionResult when denied without rationale sets PermanentlyDenied`() {
        fakePermissionManager.isGranted = false
        fakePermissionManager.shouldShowRationaleValue = false
        fakePermissionManager.requiredPermissionValue = "android.permission.READ_MEDIA_AUDIO"

        viewModel.onPermissionResult(false, mockActivity)

        assertEquals(
            PermissionUiState.PermanentlyDenied("android.permission.READ_MEDIA_AUDIO"),
            viewModel.uiState.value
        )
    }

    @Test
    fun `handleBackgroundRevocation when permission revoked transitions to Revoked`() {
        fakePermissionManager.isGranted = false

        viewModel.handleBackgroundRevocation()

        assertTrue(viewModel.uiState.value is PermissionUiState.Revoked)
        assertEquals(
            "Permission revoked while in background",
            (viewModel.uiState.value as PermissionUiState.Revoked).reason
        )
    }

    @Test
    fun `handleBackgroundRevocation when permission restored transitions to Granted`() = runTest {
        fakePermissionManager.isGranted = false
        viewModel.handleBackgroundRevocation()
        assertTrue(viewModel.uiState.value is PermissionUiState.Revoked)

        fakePermissionManager.isGranted = true
        viewModel.handleBackgroundRevocation()

        assertEquals(PermissionUiState.Granted, viewModel.uiState.value)
    }
}
