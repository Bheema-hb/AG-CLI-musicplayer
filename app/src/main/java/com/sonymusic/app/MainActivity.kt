package com.sonymusic.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sonymusic.app.core.permission.PermissionManager
import com.sonymusic.app.presentation.permission.PermissionObserver
import com.sonymusic.app.presentation.splash.LibraryScreen
import com.sonymusic.app.presentation.splash.PermissionRationaleScreen
import com.sonymusic.app.presentation.splash.SplashScreen
import com.sonymusic.app.presentation.splash.SplashUiState
import com.sonymusic.app.presentation.splash.SplashViewModel
import com.sonymusic.app.presentation.theme.SonyMusicTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var permissionManager: PermissionManager

    private val viewModel: SplashViewModel by viewModels()

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        val shouldShowRationale = ActivityCompat.shouldShowRequestPermissionRationale(
            this,
            permissionManager.getRequiredPermission()
        )
        viewModel.onPermissionResult(isGranted, shouldShowRationale)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        val initialRationale = ActivityCompat.shouldShowRequestPermissionRationale(
            this,
            permissionManager.getRequiredPermission()
        )
        viewModel.checkPermissionStatus(shouldShowRationale = initialRationale)

        setContent {
            SonyMusicTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                    PermissionObserver(
                        permissionManager = permissionManager,
                        onPermissionGranted = {
                            viewModel.checkPermissionStatus()
                        },
                        onPermissionDenied = {
                            val shouldShowRationale = ActivityCompat.shouldShowRequestPermissionRationale(
                                this@MainActivity,
                                permissionManager.getRequiredPermission()
                            )
                            viewModel.checkPermissionStatus(shouldShowRationale = shouldShowRationale)
                        }
                    )

                    when (uiState) {
                        is SplashUiState.CheckingPermissions -> {
                            SplashScreen()
                            LaunchedEffect(Unit) {
                                requestPermissionLauncher.launch(permissionManager.getRequiredPermission())
                            }
                        }

                        is SplashUiState.Authorized -> {
                            LibraryScreen()
                        }

                        is SplashUiState.ShowRationale -> {
                            PermissionRationaleScreen(
                                isPermanentlyDenied = false,
                                onRequestPermission = {
                                    requestPermissionLauncher.launch(permissionManager.getRequiredPermission())
                                },
                                onOpenSettings = {
                                    openAppSettings()
                                }
                            )
                        }

                        is SplashUiState.PermissionDenied -> {
                            PermissionRationaleScreen(
                                isPermanentlyDenied = true,
                                onRequestPermission = {
                                    requestPermissionLauncher.launch(permissionManager.getRequiredPermission())
                                },
                                onOpenSettings = {
                                    openAppSettings()
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun openAppSettings() {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", packageName, null)
        )
        startActivity(intent)
    }
}
