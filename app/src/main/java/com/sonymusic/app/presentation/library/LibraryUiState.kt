package com.sonymusic.app.presentation.library

import com.sonymusic.app.domain.model.Playlist
import com.sonymusic.app.domain.model.Song

enum class LibraryTab(val title: String) {
    ALL_SONGS("All Songs"),
    RECENTLY_PLAYED("Recently Played"),
    ALBUMS("Albums"),
    ARTISTS("Artists"),
    PLAYLISTS("Playlists")
}

data class AlbumItem(
    val albumName: String,
    val albumArtUri: String?,
    val songCount: Int
)

data class ArtistItem(
    val artistName: String,
    val songCount: Int
)

data class LibraryUiState(
    val songs: List<Song> = emptyList(),
    val filteredSongs: List<Song> = emptyList(),
    val recentlyPlayed: List<Song> = emptyList(),
    val albums: List<AlbumItem> = emptyList(),
    val artists: List<ArtistItem> = emptyList(),
    val playlists: List<Playlist> = emptyList(),
    val searchQuery: String = "",
    val selectedTab: LibraryTab = LibraryTab.ALL_SONGS,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
