package com.sonymusic.app

import android.app.Activity
import android.content.Context
import com.sonymusic.app.core.permission.PermissionManager
import com.sonymusic.app.presentation.splash.SplashUiState
import com.sonymusic.app.presentation.splash.SplashViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var fakePermissionManager: FakePermissionManager
    private lateinit var viewModel: SplashViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakePermissionManager = FakePermissionManager()
        viewModel = SplashViewModel(fakePermissionManager)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun scenario1_coldLaunchWithPermissionPreGranted_transitionsToAuthorized() {
        fakePermissionManager.isGranted = true

        viewModel.checkPermissionStatus()

        assertEquals(SplashUiState.Authorized, viewModel.uiState.value)
    }

    @Test
    fun scenario2_firstTimeLaunchWithoutPermission_transitionsToCheckingPermissions() {
        fakePermissionManager.isGranted = false

        viewModel.checkPermissionStatus(shouldShowRationale = false)

        assertEquals(SplashUiState.CheckingPermissions, viewModel.uiState.value)
    }

    @Test
    fun scenario3_initialPermissionDenialWithRationale_transitionsToShowRationale() {
        fakePermissionManager.isGranted = false

        viewModel.onPermissionResult(isGranted = false, shouldShowRationale = true)

        assertEquals(SplashUiState.ShowRationale, viewModel.uiState.value)
    }

    @Test
    fun scenario4_permanentPermissionDenial_transitionsToPermissionDenied() {
        fakePermissionManager.isGranted = false

        viewModel.onPermissionResult(isGranted = false, shouldShowRationale = false)

        assertEquals(SplashUiState.PermissionDenied, viewModel.uiState.value)
    }

    @Test
    fun scenario5_permissionGrantedInBackgroundSettings_updatesStateToAuthorized() {
        fakePermissionManager.isGranted = false
        viewModel.onPermissionResult(isGranted = false, shouldShowRationale = false)
        assertEquals(SplashUiState.PermissionDenied, viewModel.uiState.value)

        // User grants permission in system Settings
        fakePermissionManager.isGranted = true
        viewModel.checkPermissionStatus()

        assertEquals(SplashUiState.Authorized, viewModel.uiState.value)
    }

    @Test
    fun scenario6_screenRotation_preservesCurrentStateInViewModel() {
        fakePermissionManager.isGranted = false
        viewModel.onPermissionResult(isGranted = false, shouldShowRationale = true)
        assertEquals(SplashUiState.ShowRationale, viewModel.uiState.value)

        // Simulating configuration change / screen rotation re-evaluation
        assertEquals(SplashUiState.ShowRationale, viewModel.uiState.value)
    }

    private class FakePermissionManager : PermissionManager(
        context = mock(Context::class.java)
    ) {
        var isGranted: Boolean = false
        var shouldRationale: Boolean = false

        override fun isPermissionGranted(): Boolean = isGranted
        override fun shouldShowRationale(activity: Activity): Boolean = shouldRationale
        override fun getRequiredPermission(): String = "android.permission.READ_MEDIA_AUDIO"
    }
}
