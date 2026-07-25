package com.sonymusic.app.presentation.library

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicOff
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.sonymusic.app.domain.model.Playlist
import com.sonymusic.app.domain.model.Song
import com.sonymusic.app.presentation.library.components.*

@Composable
fun LibraryScreen(
    onSongClick: (Song) -> Unit = {},
    onPlaylistClick: (Playlist) -> Unit = {},
    viewModel: LibraryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var showCreatePlaylistDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Column {
                SearchTopBar(
                    query = searchQuery,
                    onQueryChange = viewModel::onSearchQueryChanged,
                    onClearQuery = { viewModel.onSearchQueryChanged("") }
                )
                LibraryTabRow(
                    selectedTab = uiState.selectedTab,
                    onTabSelected = viewModel::onTabSelected
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            } else if (uiState.errorMessage != null) {
                Text(
                    text = uiState.errorMessage ?: "Error loading media library",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                when (uiState.selectedTab) {
                    LibraryTab.ALL_SONGS -> {
                        val displayList = uiState.filteredSongs
                        if (displayList.isEmpty()) {
                            if (searchQuery.isNotBlank()) {
                                EmptyStateView(
                                    icon = Icons.Default.SearchOff,
                                    message = "No songs found matching '$searchQuery'"
                                )
                            } else {
                                EmptyStateView(
                                    icon = Icons.Default.MusicOff,
                                    message = "No music files found on device"
                                )
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(vertical = 8.dp)
                            ) {
                                items(displayList, key = { it.id }) { song ->
                                    SongListItem(
                                        song = song,
                                        onSongClick = { selected ->
                                            viewModel.onSongSelected(selected)
                                            onSongClick(selected)
                                        },
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        playlists = uiState.playlists,
                                        onAddToPlaylist = { songItem, playlist ->
                                            viewModel.addSongToPlaylist(playlist.id, songItem.id)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    LibraryTab.RECENTLY_PLAYED -> {
                        val recentlyPlayed = uiState.recentlyPlayed
                        if (recentlyPlayed.isEmpty()) {
                            EmptyStateView(
                                icon = Icons.Default.MusicOff,
                                message = "No recently played tracks yet"
                            )
                        } else {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(vertical = 8.dp)
                            ) {
                                items(recentlyPlayed, key = { it.id }) { song ->
                                    SongListItem(
                                        song = song,
                                        onSongClick = { selected ->
                                            viewModel.onSongSelected(selected)
                                            onSongClick(selected)
                                        },
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        playlists = uiState.playlists,
                                        onAddToPlaylist = { songItem, playlist ->
                                            viewModel.addSongToPlaylist(playlist.id, songItem.id)
                                        }
                                    )
                                }
                            }
                        }
                    }

                    LibraryTab.ALBUMS -> {
                        AlbumGridContent(
                            albums = uiState.albums,
                            onAlbumClick = { /* Filter or navigate to album details */ }
                        )
                    }

                    LibraryTab.ARTISTS -> {
                        ArtistListContent(
                            artists = uiState.artists,
                            onArtistClick = { /* Filter or navigate to artist details */ }
                        )
                    }

                    LibraryTab.PLAYLISTS -> {
                        PlaylistContent(
                            playlists = uiState.playlists,
                            onPlaylistClick = onPlaylistClick,
                            onCreatePlaylistClick = { showCreatePlaylistDialog = true }
                        )
                    }
                }
            }
        }

        if (showCreatePlaylistDialog) {
            CreatePlaylistDialog(
                onDismiss = { showCreatePlaylistDialog = false },
                onCreatePlaylist = viewModel::createPlaylist
            )
        }
    }
}
