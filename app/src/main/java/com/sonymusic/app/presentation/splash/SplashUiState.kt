package com.sonymusic.app.presentation.splash

sealed interface SplashUiState {
    data object CheckingPermissions : SplashUiState
    data object PermissionDenied : SplashUiState
    data object ShowRationale : SplashUiState
    data object Authorized : SplashUiState
}
