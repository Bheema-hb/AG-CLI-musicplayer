package com.sonymusic.app.presentation.permission

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver

@Composable
fun PermissionObserver(
    permissionViewModel: PermissionViewModelContract,
    onPermissionGranted: () -> Unit = {},
    onPermissionRevoked: () -> Unit = {}
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                permissionViewModel.evaluatePermission()
                permissionViewModel.handleBackgroundRevocation()
                when (permissionViewModel.uiState.value) {
                    is PermissionUiState.Granted -> onPermissionGranted()
                    is PermissionUiState.Revoked -> onPermissionRevoked()
                    else -> {}
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}
