package com.sonymusic.app.domain.model

data class Song(
    val id: String = "",
    val title: String = "",
    val artist: String = "",
    val album: String = "",
    val durationMs: Long = 0L,
    val mediaUri: String = ""
)
