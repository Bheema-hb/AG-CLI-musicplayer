package com.sonymusic.app.domain.repository

import com.sonymusic.app.domain.model.Playlist
import com.sonymusic.app.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    fun getSongs(): Flow<List<Song>>
    fun searchSongs(query: String): Flow<List<Song>>
    fun getRecentlyPlayedSongs(): Flow<List<Song>>
    fun getFavoriteSongs(): Flow<List<Song>>
    fun getPlaylists(): Flow<List<Playlist>>
    fun getSongsForPlaylist(playlistId: Long): Flow<List<Song>>
    suspend fun markRecentlyPlayed(songId: Long)
    suspend fun toggleFavorite(songId: Long, isFavorite: Boolean)
    suspend fun createPlaylist(name: String): Long
    suspend fun addSongToPlaylist(playlistId: Long, songId: Long)
    suspend fun removeSongFromPlaylist(playlistId: Long, songId: Long)
    suspend fun deletePlaylist(playlistId: Long)
}
