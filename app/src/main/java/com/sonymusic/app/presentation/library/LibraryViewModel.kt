package com.sonymusic.app.presentation.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sonymusic.app.domain.model.Song
import com.sonymusic.app.domain.repository.MusicRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val musicRepository: MusicRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTab = MutableStateFlow(LibraryTab.ALL_SONGS)
    val selectedTab: StateFlow<LibraryTab> = _selectedTab.asStateFlow()

    private val _debouncedQuery = _searchQuery
        .debounce(300L)
        .distinctUntilChanged()

    val uiState: StateFlow<LibraryUiState> = combine(
        musicRepository.getSongs(),
        musicRepository.getRecentlyPlayedSongs(),
        musicRepository.getPlaylists(),
        _debouncedQuery,
        _selectedTab
    ) { songs, recentlyPlayed, playlists, query, tab ->
        val filtered = if (query.isBlank()) {
            songs
        } else {
            songs.filter { song ->
                song.title.contains(query, ignoreCase = true) ||
                        song.artist.contains(query, ignoreCase = true) ||
                        song.album.contains(query, ignoreCase = true)
            }
        }

        val albums = songs.groupBy { it.album }
            .map { (albumName, albumSongs) ->
                AlbumItem(
                    albumName = albumName,
                    albumArtUri = albumSongs.firstOrNull()?.albumArtUriString,
                    songCount = albumSongs.size
                )
            }.sortedBy { it.albumName }

        val artists = songs.groupBy { it.artist }
            .map { (artistName, artistSongs) ->
                ArtistItem(
                    artistName = artistName,
                    songCount = artistSongs.size
                )
            }.sortedBy { it.artistName }

        LibraryUiState(
            songs = songs,
            filteredSongs = filtered,
            recentlyPlayed = recentlyPlayed,
            albums = albums,
            artists = artists,
            playlists = playlists,
            searchQuery = query,
            selectedTab = tab,
            isLoading = false
        )
    }.catch { e ->
        emit(
            LibraryUiState(
                isLoading = false,
                errorMessage = e.message ?: "An unexpected error occurred"
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LibraryUiState(isLoading = true)
    )

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onTabSelected(tab: LibraryTab) {
        _selectedTab.value = tab
    }

    fun createPlaylist(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            musicRepository.createPlaylist(name.trim())
        }
    }

    fun toggleFavorite(song: Song) {
        viewModelScope.launch {
            musicRepository.toggleFavorite(song.id, !song.isFavorite)
        }
    }

    fun addSongToPlaylist(playlistId: Long, songId: Long) {
        viewModelScope.launch {
            musicRepository.addSongToPlaylist(playlistId, songId)
        }
    }

    fun onSongSelected(song: Song) {
        viewModelScope.launch {
            musicRepository.markRecentlyPlayed(song.id)
        }
    }
}
