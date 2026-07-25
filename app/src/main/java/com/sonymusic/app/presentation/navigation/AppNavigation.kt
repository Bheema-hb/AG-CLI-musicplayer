package com.sonymusic.app.presentation.navigation

import androidx.compose.runtime.Composable
import com.sonymusic.app.presentation.library.LibraryScreen

@Composable
fun AppNavigation() {
    LibraryScreen(
        onSongClick = { song ->
            // Playback trigger callback - passes song to playback service controller
        },
        onPlaylistClick = { playlist ->
            // Open playlist tracks
        }
    )
}
