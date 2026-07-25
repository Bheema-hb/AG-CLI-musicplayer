package com.sonymusic.app.presentation.permission

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun PermissionScreen(
    viewModel: PermissionViewModelContract,
    onPermissionGrantedContent: @Composable () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity
    val uiState by viewModel.uiState.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        activity?.let {
            viewModel.onPermissionResult(isGranted, it)
        }
    }

    PermissionObserver(
        permissionViewModel = viewModel,
        onPermissionGranted = {
            activity?.let { viewModel.evaluatePermission(it) }
        },
        onPermissionRevoked = {
            viewModel.handleBackgroundRevocation()
        }
    )

    LaunchedEffect(Unit) {
        viewModel.evaluatePermission(activity)
    }

    when (val state = uiState) {
        is PermissionUiState.Checking -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is PermissionUiState.Granted -> {
            onPermissionGrantedContent()
        }
        is PermissionUiState.ShowRationale -> {
            PermissionRationaleScreen(
                onRequestPermission = {
                    permissionLauncher.launch(state.permission)
                }
            )
        }
        is PermissionUiState.PermanentlyDenied -> {
            PermanentlyDeniedScreen(
                onOpenSettings = {
                    viewModel.openAppSettings(context)
                }
            )
        }
        is PermissionUiState.Revoked -> {
            PermissionRationaleScreen(
                onRequestPermission = {
                    activity?.let { viewModel.evaluatePermission(it) }
                }
            )
        }
    }
}
