package com.sonymusic.app.domain.model

data class Song(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val contentUriString: String,
    val albumArtUriString: String?,
    val isFavorite: Boolean = false
)
