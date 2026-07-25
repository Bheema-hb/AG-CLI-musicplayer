package com.sonymusic.app

import android.app.Activity
import com.sonymusic.app.core.permission.PermissionManagerContract

class FakePermissionManager(
    var requiredPermissionValue: String = "android.permission.READ_MEDIA_AUDIO",
    var isGranted: Boolean = false,
    var shouldShowRationaleValue: Boolean = false
) : PermissionManagerContract {

    override fun getRequiredPermission(): String = requiredPermissionValue

    override fun isPermissionGranted(): Boolean = isGranted

    override fun shouldShowRationale(activity: Activity): Boolean = shouldShowRationaleValue
}
