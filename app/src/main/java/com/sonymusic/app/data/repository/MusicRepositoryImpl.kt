package com.sonymusic.app.data.repository

import com.sonymusic.app.data.local.dao.PlaylistDao
import com.sonymusic.app.data.local.entity.FavoriteSongEntity
import com.sonymusic.app.data.local.entity.PlaylistEntity
import com.sonymusic.app.data.local.entity.PlaylistSongCrossRef
import com.sonymusic.app.data.local.entity.RecentlyPlayedEntity
import com.sonymusic.app.data.local.mediastore.MediaStoreDataSource
import com.sonymusic.app.domain.model.Playlist
import com.sonymusic.app.domain.model.Song
import com.sonymusic.app.domain.repository.MusicRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import javax.inject.Inject
import javax.inject.Singleton

@OptIn(ExperimentalCoroutinesApi::class)
@Singleton
class MusicRepositoryImpl @Inject constructor(
    private val mediaStoreDataSource: MediaStoreDataSource,
    private val playlistDao: PlaylistDao
) : MusicRepository {

    private fun getRawSongsFlow(): Flow<List<Song>> = flow {
        emit(mediaStoreDataSource.fetchAudioFiles())
    }

    override fun getSongs(): Flow<List<Song>> {
        return combine(
            getRawSongsFlow(),
            playlistDao.getFavoriteSongIds()
        ) { songs, favoriteIds ->
            val favSet = favoriteIds.toSet()
            songs.map { song ->
                song.copy(isFavorite = favSet.contains(song.id))
            }
        }
    }

    override fun searchSongs(query: String): Flow<List<Song>> {
        return getSongs().map { songs ->
            if (query.isBlank()) {
                songs
            } else {
                songs.filter { song ->
                    song.title.contains(query, ignoreCase = true) ||
                            song.artist.contains(query, ignoreCase = true) ||
                            song.album.contains(query, ignoreCase = true)
                }
            }
        }
    }

    override fun getRecentlyPlayedSongs(): Flow<List<Song>> {
        return combine(
            getSongs(),
            playlistDao.getRecentlyPlayedSongIds()
        ) { songs, recentIds ->
            val songMap = songs.associateBy { it.id }
            recentIds.mapNotNull { id -> songMap[id] }
        }
    }

    override fun getFavoriteSongs(): Flow<List<Song>> {
        return combine(
            getSongs(),
            playlistDao.getFavoriteSongIds()
        ) { songs, favoriteIds ->
            val songMap = songs.associateBy { it.id }
            favoriteIds.mapNotNull { id -> songMap[id] }
        }
    }

    override fun getPlaylists(): Flow<List<Playlist>> {
        return playlistDao.getAllPlaylists().flatMapLatest { entities ->
            if (entities.isEmpty()) {
                flowOf(emptyList())
            } else {
                combine(entities.map { entity ->
                    playlistDao.getSongCountInPlaylist(entity.id).map { count ->
                        Playlist(
                            id = entity.id,
                            name = entity.name,
                            songCount = count,
                            createdAt = entity.createdAt
                        )
                    }
                }) { array -> array.toList() }
            }
        }
    }

    override fun getSongsForPlaylist(playlistId: Long): Flow<List<Song>> {
        return combine(
            getSongs(),
            playlistDao.getSongIdsInPlaylist(playlistId)
        ) { songs, playlistSongIds ->
            val songMap = songs.associateBy { it.id }
            playlistSongIds.mapNotNull { id -> songMap[id] }
        }
    }

    override suspend fun markRecentlyPlayed(songId: Long) {
        playlistDao.insertRecentlyPlayed(
            RecentlyPlayedEntity(songId = songId, playedAt = System.currentTimeMillis())
        )
    }

    override suspend fun toggleFavorite(songId: Long, isFavorite: Boolean) {
        if (isFavorite) {
            playlistDao.markFavorite(
                FavoriteSongEntity(songId = songId, addedAt = System.currentTimeMillis())
            )
        } else {
            playlistDao.removeFavorite(songId)
        }
    }

    override suspend fun createPlaylist(name: String): Long {
        return playlistDao.insertPlaylist(PlaylistEntity(name = name))
    }

    override suspend fun addSongToPlaylist(playlistId: Long, songId: Long) {
        playlistDao.addSongToPlaylist(PlaylistSongCrossRef(playlistId = playlistId, songId = songId))
    }

    override suspend fun removeSongFromPlaylist(playlistId: Long, songId: Long) {
        playlistDao.removeSongFromPlaylist(playlistId = playlistId, songId = songId)
    }

    override suspend fun deletePlaylist(playlistId: Long) {
        playlistDao.deletePlaylist(playlistId)
    }
}
