package com.sonymusic.app.presentation.player

import com.sonymusic.app.domain.model.Song

data class PlayerUiState(
    val currentSong: Song? = null,
    val isPlaying: Boolean = false,
    val currentPlaybackPosition: Long = 0L,
    val totalDuration: Long = 0L,
    val isFavorite: Boolean = false,
    val fftData: FloatArray = FloatArray(8) { 0.1f }
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as PlayerUiState

        if (currentSong != other.currentSong) return false
        if (isPlaying != other.isPlaying) return false
        if (currentPlaybackPosition != other.currentPlaybackPosition) return false
        if (totalDuration != other.totalDuration) return false
        if (isFavorite != other.isFavorite) return false
        if (!fftData.contentEquals(other.fftData)) return false

        return true
    }

    override fun hashCode(): Int {
        var result = currentSong?.hashCode() ?: 0
        result = 31 * result + isPlaying.hashCode()
        result = 31 * result + currentPlaybackPosition.hashCode()
        result = 31 * result + totalDuration.hashCode()
        result = 31 * result + isFavorite.hashCode()
        result = 31 * result + fftData.contentHashCode()
        return result
    }
}
