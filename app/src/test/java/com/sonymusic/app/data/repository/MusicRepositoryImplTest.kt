package com.sonymusic.app.data.repository

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.sonymusic.app.core.database.AppDatabase
import com.sonymusic.app.data.local.dao.PlaylistDao
import com.sonymusic.app.data.local.mediastore.MediaStoreDataSource
import com.sonymusic.app.domain.model.Song
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

class FakeMediaStoreDataSource(
    private val mockSongs: List<Song>
) : MediaStoreDataSource(ApplicationProvider.getApplicationContext()) {
    override suspend fun fetchAudioFiles(): List<Song> = mockSongs
}

@RunWith(RobolectricTestRunner::class)
class MusicRepositoryImplTest {

    private lateinit var database: AppDatabase
    private lateinit var dao: PlaylistDao
    private lateinit var sampleSongs: List<Song>

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()
        dao = database.playlistDao()

        sampleSongs = listOf(
            Song(101L, "Alpha Song", "Artist A", "Album 1", 200000L, "content://media/101", null),
            Song(102L, "Beta Track", "Artist B", "Album 2", 180000L, "content://media/102", null),
            Song(103L, "Gamma Tune", "Artist A", "Album 1", 240000L, "content://media/103", null)
        )
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun testGetSongsWithFavorites() = runBlocking {
        val fakeDataSource = FakeMediaStoreDataSource(sampleSongs)
        val repository = MusicRepositoryImpl(fakeDataSource, dao)

        dao.markFavorite(com.sonymusic.app.data.local.entity.FavoriteSongEntity(102L))

        val songs = repository.getSongs().first()
        assertEquals(3, songs.size)
        assertFalse(songs[0].isFavorite)
        assertTrue(songs[1].isFavorite)
        assertFalse(songs[2].isFavorite)
    }

    @Test
    fun testSearchSongs() = runBlocking {
        val fakeDataSource = FakeMediaStoreDataSource(sampleSongs)
        val repository = MusicRepositoryImpl(fakeDataSource, dao)

        val searchResults = repository.searchSongs("beta").first()
        assertEquals(1, searchResults.size)
        assertEquals("Beta Track", searchResults[0].title)

        val artistResults = repository.searchSongs("Artist A").first()
        assertEquals(2, artistResults.size)
    }

    @Test
    fun testRecentlyPlayedFiltersStaleMediaFiles() = runBlocking {
        val fakeDataSource = FakeMediaStoreDataSource(sampleSongs)
        val repository = MusicRepositoryImpl(fakeDataSource, dao)

        repository.markRecentlyPlayed(101L)
        repository.markRecentlyPlayed(999L) // Stale song ID no longer on disk

        val recentSongs = repository.getRecentlyPlayedSongs().first()
        assertEquals(1, recentSongs.size)
        assertEquals(101L, recentSongs[0].id)
    }

    @Test
    fun testPlaylistsAndSongAssociation() = runBlocking {
        val fakeDataSource = FakeMediaStoreDataSource(sampleSongs)
        val repository = MusicRepositoryImpl(fakeDataSource, dao)

        val playlistId = repository.createPlaylist("Workout")
        repository.addSongToPlaylist(playlistId, 101L)
        repository.addSongToPlaylist(playlistId, 103L)

        val playlistSongs = repository.getSongsForPlaylist(playlistId).first()
        assertEquals(2, playlistSongs.size)
        assertEquals(listOf(101L, 103L), playlistSongs.map { it.id })

        val playlists = repository.getPlaylists().first()
        assertEquals(1, playlists.size)
        assertEquals("Workout", playlists[0].name)
        assertEquals(2, playlists[0].songCount)
    }

    @Test
    fun testEmptyStorageReturnsEmptyList() = runBlocking {
        val fakeDataSource = FakeMediaStoreDataSource(emptyList())
        val repository = MusicRepositoryImpl(fakeDataSource, dao)

        val songs = repository.getSongs().first()
        assertTrue(songs.isEmpty())
    }
}
