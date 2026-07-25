package com.sonymusic.app.presentation.permission

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.sonymusic.app.core.permission.PermissionManager

@Composable
fun PermissionObserver(
    permissionManager: PermissionManager,
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (permissionManager.isPermissionGranted()) {
                    onPermissionGranted()
                } else {
                    onPermissionDenied()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
}
