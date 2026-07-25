package com.sonymusic.app.service

import com.sonymusic.app.domain.model.MediaPlaybackState
import com.sonymusic.app.domain.model.Song
import kotlinx.coroutines.flow.StateFlow

interface MediaControllerManager {
    val playbackState: StateFlow<MediaPlaybackState>

    fun playTrack(song: Song, playlist: List<Song> = emptyList())
    fun play()
    fun pause()
    fun seekTo(positionMs: Long)
    fun skipToNext()
    fun skipToPrevious()
    fun release()
}
