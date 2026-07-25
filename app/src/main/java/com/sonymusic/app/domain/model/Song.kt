package com.sonymusic.app.domain.model

data class Song(
    val id: Long = 0L,
    val title: String,
    val artist: String,
    val album: String? = null,
    val duration: Long = 0L,
    val albumArtUriString: String? = null,
    val contentUriString: String = ""
)
