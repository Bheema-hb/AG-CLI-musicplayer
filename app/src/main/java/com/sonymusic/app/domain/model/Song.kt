package com.sonymusic.app.domain.model

data class Song(
    val id: Long = 0L,
    val title: String,
    val artist: String,
    val album: String,
    val durationMs: Long = 0L,
    val contentUriString: String,
    val albumArtUriString: String? = null,
    val isFavorite: Boolean = false
)
