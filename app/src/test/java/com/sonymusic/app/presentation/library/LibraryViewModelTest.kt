package com.sonymusic.app.presentation.library

import com.sonymusic.app.domain.model.Playlist
import com.sonymusic.app.domain.model.Song
import com.sonymusic.app.domain.repository.MusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LibraryViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var fakeRepository: FakeMusicRepository
    private lateinit var viewModel: LibraryViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakeRepository = FakeMusicRepository()

        // Seed test songs
        val sampleSongs = listOf(
            Song(1L, "Bohemian Rhapsody", "Queen", "A Night at the Opera", 354000L, "content://1", "art://1", false),
            Song(2L, "Yellow Submarine", "The Beatles", "Yellow Submarine", 158000L, "content://2", "art://2", false),
            Song(3L, "Hey Jude", "The Beatles", "Single", 431000L, "content://3", "art://3", true),
            Song(4L, "Hotel California", "Eagles", "Hotel California", 391000L, "content://4", "art://4", false)
        )
        fakeRepository.setSongs(sampleSongs)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial uiState contains all songs and correct tab`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(4, state.songs.size)
        assertEquals(4, state.filteredSongs.size)
        assertEquals(LibraryTab.ALL_SONGS, state.selectedTab)
    }

    @Test
    fun `search query filters songs by title, artist, or album after 300ms debounce`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        viewModel.onSearchQueryChanged("Beatles")
        testScheduler.advanceTimeBy(350L)
        testScheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(2, state.filteredSongs.size)
        assertTrue(state.filteredSongs.all { it.artist.contains("Beatles", ignoreCase = true) })
    }

    @Test
    fun `clearing search query restores full song list`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        viewModel.onSearchQueryChanged("Beatles")
        testScheduler.advanceTimeBy(350L)
        testScheduler.advanceUntilIdle()
        assertEquals(2, viewModel.uiState.value.filteredSongs.size)

        viewModel.onSearchQueryChanged("")
        testScheduler.advanceTimeBy(350L)
        testScheduler.advanceUntilIdle()

        assertEquals(4, viewModel.uiState.value.filteredSongs.size)
    }

    @Test
    fun `tab selection updates selectedTab in uiState`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        viewModel.onTabSelected(LibraryTab.ALBUMS)
        testScheduler.advanceUntilIdle()

        assertEquals(LibraryTab.ALBUMS, viewModel.uiState.value.selectedTab)
    }

    @Test
    fun `albums and artists are correctly categorized from songs`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(4, state.albums.size) // 4 distinct albums
        assertEquals(3, state.artists.size) // Queen, The Beatles, Eagles

        val beatles = state.artists.find { it.artistName == "The Beatles" }
        assertNotNull(beatles)
        assertEquals(2, beatles?.songCount)
    }

    @Test
    fun `createPlaylist invokes repository createPlaylist`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        viewModel.createPlaylist("Road Trip")
        testScheduler.advanceUntilIdle()

        val playlists = fakeRepository.getPlaylists().first()
        assertEquals(1, playlists.size)
        assertEquals("Road Trip", playlists[0].name)
    }

    @Test
    fun `toggleFavorite toggles favorite status in repository`() = runTest {
        viewModel = LibraryViewModel(fakeRepository)
        backgroundScope.launch { viewModel.uiState.collect {} }
        testScheduler.advanceUntilIdle()

        val targetSong = fakeRepository.songsFlow.value.first()
        assertFalse(targetSong.isFavorite)

        viewModel.toggleFavorite(targetSong)
        testScheduler.advanceUntilIdle()

        val updatedSong = fakeRepository.songsFlow.value.first()
        assertTrue(updatedSong.isFavorite)
    }
}

private class FakeMusicRepository : MusicRepository {
    val songsFlow = MutableStateFlow<List<Song>>(emptyList())
    val recentlyPlayedFlow = MutableStateFlow<List<Song>>(emptyList())
    val playlistsFlow = MutableStateFlow<List<Playlist>>(emptyList())

    fun setSongs(songs: List<Song>) {
        songsFlow.value = songs
    }

    override fun getSongs(): Flow<List<Song>> = songsFlow

    override fun searchSongs(query: String): Flow<List<Song>> = songsFlow

    override fun getRecentlyPlayedSongs(): Flow<List<Song>> = recentlyPlayedFlow

    override fun getFavoriteSongs(): Flow<List<Song>> = songsFlow

    override fun getPlaylists(): Flow<List<Playlist>> = playlistsFlow

    override fun getSongsForPlaylist(playlistId: Long): Flow<List<Song>> = songsFlow

    override suspend fun markRecentlyPlayed(songId: Long) {
        val song = songsFlow.value.find { it.id == songId }
        if (song != null) {
            recentlyPlayedFlow.value = listOf(song) + recentlyPlayedFlow.value
        }
    }

    override suspend fun toggleFavorite(songId: Long, isFavorite: Boolean) {
        songsFlow.value = songsFlow.value.map { song ->
            if (song.id == songId) song.copy(isFavorite = isFavorite) else song
        }
    }

    override suspend fun createPlaylist(name: String): Long {
        val newId = (playlistsFlow.value.size + 1).toLong()
        val newPlaylist = Playlist(newId, name, 0, System.currentTimeMillis())
        playlistsFlow.value = playlistsFlow.value + newPlaylist
        return newId
    }

    override suspend fun addSongToPlaylist(playlistId: Long, songId: Long) {
        playlistsFlow.value = playlistsFlow.value.map { p ->
            if (p.id == playlistId) p.copy(songCount = p.songCount + 1) else p
        }
    }

    override suspend fun removeSongFromPlaylist(playlistId: Long, songId: Long) {}

    override suspend fun deletePlaylist(playlistId: Long) {
        playlistsFlow.value = playlistsFlow.value.filterNot { it.id == playlistId }
    }
}
