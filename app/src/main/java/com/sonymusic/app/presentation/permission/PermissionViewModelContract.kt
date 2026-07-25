package com.sonymusic.app.presentation.permission

import android.app.Activity
import android.content.Context
import kotlinx.coroutines.flow.StateFlow

interface PermissionViewModelContract {
    val uiState: StateFlow<PermissionUiState>
    fun evaluatePermission(activity: Activity? = null)
    fun onPermissionResult(isGranted: Boolean, activity: Activity)
    fun handleBackgroundRevocation()
    fun openAppSettings(context: Context)
}
