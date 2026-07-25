package com.sonymusic.app.presentation.base

import androidx.compose.runtime.Composable

@Composable
fun BaseScreen(content: @Composable () -> Unit) {
    content()
}
