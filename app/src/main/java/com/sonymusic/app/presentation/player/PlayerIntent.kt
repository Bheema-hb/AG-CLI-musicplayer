package com.sonymusic.app.presentation.player

sealed interface PlayerIntent {
    object TogglePlayPause : PlayerIntent
    object SkipToNext : PlayerIntent
    object SkipToPrevious : PlayerIntent
    data class SeekTo(val positionMs: Long) : PlayerIntent
    object ToggleFavorite : PlayerIntent
}
