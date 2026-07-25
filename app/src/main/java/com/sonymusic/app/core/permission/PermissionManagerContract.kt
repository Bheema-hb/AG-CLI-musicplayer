package com.sonymusic.app.core.permission

import android.app.Activity

interface PermissionManagerContract {
    fun getRequiredPermission(): String
    fun isPermissionGranted(): Boolean
    fun shouldShowRationale(activity: Activity): Boolean
}
