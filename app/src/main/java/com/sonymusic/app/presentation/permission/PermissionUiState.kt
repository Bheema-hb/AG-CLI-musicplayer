package com.sonymusic.app.presentation.permission

sealed interface PermissionUiState {
    object Checking : PermissionUiState
    object Granted : PermissionUiState
    data class ShowRationale(val permission: String) : PermissionUiState
    data class PermanentlyDenied(val permission: String) : PermissionUiState
    data class Revoked(val reason: String) : PermissionUiState
}
