package com.sonymusic.app.core.resiliency

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PermissionObserver @Inject constructor(
    @ApplicationContext private val context: Context
) : DefaultLifecycleObserver {

    private var onPermissionRevokedCallback: ((String) -> Unit)? = null

    fun setOnPermissionRevokedCallback(callback: ((String) -> Unit)?) {
        this.onPermissionRevokedCallback = callback
    }

    override fun onResume(owner: LifecycleOwner) {
        super.onResume(owner)
        checkPermissions()
    }

    fun checkPermissions(): Boolean {
        val requiredPermission = getRequiredAudioPermission()
        val isGranted = ContextCompat.checkSelfPermission(
            context,
            requiredPermission
        ) == PackageManager.PERMISSION_GRANTED

        if (!isGranted) {
            onPermissionRevokedCallback?.invoke(requiredPermission)
        }
        return isGranted
    }

    fun getRequiredAudioPermission(): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_AUDIO
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }
    }
}
