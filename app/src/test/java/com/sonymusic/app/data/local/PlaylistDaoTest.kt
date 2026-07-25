package com.sonymusic.app.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.sonymusic.app.core.database.AppDatabase
import com.sonymusic.app.data.local.dao.PlaylistDao
import com.sonymusic.app.data.local.entity.FavoriteSongEntity
import com.sonymusic.app.data.local.entity.PlaylistEntity
import com.sonymusic.app.data.local.entity.PlaylistSongCrossRef
import com.sonymusic.app.data.local.entity.RecentlyPlayedEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class PlaylistDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var dao: PlaylistDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()
        dao = database.playlistDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun testMarkAndRemoveFavorite() = runBlocking {
        dao.markFavorite(FavoriteSongEntity(songId = 201))
        assertTrue(dao.isFavorite(201).first())
        assertEquals(listOf(201L), dao.getFavoriteSongIds().first())

        dao.removeFavorite(201)
        assertFalse(dao.isFavorite(201).first())
        assertTrue(dao.getFavoriteSongIds().first().isEmpty())
    }

    @Test
    fun testRecentlyPlayedOrderAndIdempotency() = runBlocking {
        dao.insertRecentlyPlayed(RecentlyPlayedEntity(songId = 301, playedAt = 1000L))
        dao.insertRecentlyPlayed(RecentlyPlayedEntity(songId = 302, playedAt = 2000L))

        var recentIds = dao.getRecentlyPlayedSongIds().first()
        assertEquals(listOf(302L, 301L), recentIds)

        // Update timestamp for 301 (Idempotency)
        dao.insertRecentlyPlayed(RecentlyPlayedEntity(songId = 301, playedAt = 3000L))
        recentIds = dao.getRecentlyPlayedSongIds().first()
        assertEquals(listOf(301L, 302L), recentIds)
    }

    @Test
    fun testPlaylistCreationAndSongManagement() = runBlocking {
        val playlistId = dao.insertPlaylist(PlaylistEntity(name = "Rock"))
        dao.addSongToPlaylist(PlaylistSongCrossRef(playlistId = playlistId, songId = 401))
        dao.addSongToPlaylist(PlaylistSongCrossRef(playlistId = playlistId, songId = 402))

        val songIds = dao.getSongIdsInPlaylist(playlistId).first()
        assertEquals(listOf(401L, 402L), songIds)
        assertEquals(2, dao.getSongCountInPlaylist(playlistId).first())

        dao.removeSongFromPlaylist(playlistId, 401)
        assertEquals(listOf(402L), dao.getSongIdsInPlaylist(playlistId).first())

        dao.deletePlaylist(playlistId)
        assertTrue(dao.getAllPlaylists().first().isEmpty())
    }
}
