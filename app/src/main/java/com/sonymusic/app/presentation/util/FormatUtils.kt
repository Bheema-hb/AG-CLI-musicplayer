package com.sonymusic.app.presentation.util

import java.util.Locale
import java.util.concurrent.TimeUnit

fun Long.formatMinSec(): String {
    if (this <= 0L) return "0:00"
    val totalSeconds = TimeUnit.MILLISECONDS.toSeconds(this)
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return String.format(Locale.getDefault(), "%d:%02d", minutes, seconds)
}
