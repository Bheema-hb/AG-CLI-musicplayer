package com.sonymusic.app.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sonymusic.app.core.permission.PermissionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

interface SplashViewModelContract {
    val uiState: StateFlow<SplashUiState>
    fun evaluatePermissions(shouldShowRationale: Boolean = false)
    fun onPermissionResult(isGranted: Boolean, shouldShowRationale: Boolean = false)
}

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val permissionManager: PermissionManager
) : ViewModel(), SplashViewModelContract {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.CheckingPermissions)
    override val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    fun checkPermissionStatus(shouldShowRationale: Boolean = false) {
        evaluatePermissions(shouldShowRationale)
    }

    override fun evaluatePermissions(shouldShowRationale: Boolean) {
        viewModelScope.launch {
            if (permissionManager.isPermissionGranted()) {
                _uiState.value = SplashUiState.Authorized
            } else if (shouldShowRationale) {
                _uiState.value = SplashUiState.ShowRationale
            } else {
                _uiState.value = SplashUiState.CheckingPermissions
            }
        }
    }

    override fun onPermissionResult(isGranted: Boolean, shouldShowRationale: Boolean) {
        viewModelScope.launch {
            if (isGranted) {
                _uiState.value = SplashUiState.Authorized
            } else if (shouldShowRationale) {
                _uiState.value = SplashUiState.ShowRationale
            } else {
                _uiState.value = SplashUiState.PermissionDenied
            }
        }
    }
}
