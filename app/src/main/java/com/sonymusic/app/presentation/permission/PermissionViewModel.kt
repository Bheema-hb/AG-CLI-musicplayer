package com.sonymusic.app.presentation.permission

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sonymusic.app.core.permission.PermissionManagerContract
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PermissionViewModel @Inject constructor(
    private val permissionManager: PermissionManagerContract
) : ViewModel(), PermissionViewModelContract {

    private val _uiState = MutableStateFlow<PermissionUiState>(PermissionUiState.Checking)
    override val uiState: StateFlow<PermissionUiState> = _uiState.asStateFlow()

    override fun evaluatePermission(activity: Activity?) {
        viewModelScope.launch {
            val permission = permissionManager.getRequiredPermission()
            val isGranted = permissionManager.isPermissionGranted()

            if (isGranted) {
                _uiState.value = PermissionUiState.Granted
            } else if (activity != null && permissionManager.shouldShowRationale(activity)) {
                _uiState.value = PermissionUiState.ShowRationale(permission)
            } else if (activity != null) {
                _uiState.value = PermissionUiState.PermanentlyDenied(permission)
            } else {
                if (_uiState.value !is PermissionUiState.PermanentlyDenied) {
                    _uiState.value = PermissionUiState.ShowRationale(permission)
                }
            }
        }
    }

    override fun onPermissionResult(isGranted: Boolean, activity: Activity) {
        val permission = permissionManager.getRequiredPermission()
        if (isGranted) {
            _uiState.value = PermissionUiState.Granted
        } else if (permissionManager.shouldShowRationale(activity)) {
            _uiState.value = PermissionUiState.ShowRationale(permission)
        } else {
            _uiState.value = PermissionUiState.PermanentlyDenied(permission)
        }
    }

    override fun handleBackgroundRevocation() {
        val isGranted = permissionManager.isPermissionGranted()
        if (!isGranted) {
            _uiState.value = PermissionUiState.Revoked("Permission revoked while in background")
        } else if (_uiState.value is PermissionUiState.Revoked ||
            _uiState.value is PermissionUiState.PermanentlyDenied ||
            _uiState.value is PermissionUiState.ShowRationale
        ) {
            _uiState.value = PermissionUiState.Granted
        }
    }

    override fun openAppSettings(context: Context) {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", context.packageName, null)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(intent)
    }
}
