package com.sonymusic.app.service

import android.content.ComponentName
import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import com.sonymusic.app.domain.model.MediaPlaybackState
import com.sonymusic.app.domain.model.Song
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MediaControllerManagerImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : MediaControllerManager {

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    private var controllerFuture: ListenableFuture<MediaController>? = null
    private var mediaController: MediaController? = null

    private val _playbackState = MutableStateFlow(MediaPlaybackState())
    override val playbackState: StateFlow<MediaPlaybackState> = _playbackState.asStateFlow()

    private val progressTracker = PlaybackTracker(scope) { position, duration ->
        _playbackState.value = _playbackState.value.copy(
            currentPosition = position,
            duration = duration
        )
    }

    init {
        initializeController()
    }

    private fun initializeController() {
        val sessionToken = SessionToken(
            context,
            ComponentName(context, MusicPlaybackService::class.java)
        )
        controllerFuture = MediaController.Builder(context, sessionToken).buildAsync()
        controllerFuture?.addListener({
            try {
                mediaController = controllerFuture?.get()
                setupPlayerListener()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, MoreExecutors.directExecutor())
    }

    private fun setupPlayerListener() {
        val controller = mediaController ?: return
        controller.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _playbackState.value = _playbackState.value.copy(isPlaying = isPlaying)
                if (isPlaying) {
                    progressTracker.startPolling(controller)
                } else {
                    progressTracker.stopPolling()
                }
            }

            override fun onPlaybackStateChanged(state: Int) {
                _playbackState.value = _playbackState.value.copy(playbackState = state)
            }

            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                val song = mediaItem?.localConfiguration?.tag as? Song
                _playbackState.value = _playbackState.value.copy(currentSong = song)
            }

            override fun onPlayerError(error: PlaybackException) {
                _playbackState.value = _playbackState.value.copy(
                    playbackState = MediaPlaybackState.STATE_IDLE,
                    errorMessage = error.localizedMessage ?: "Playback error occurred"
                )
            }
        })
    }

    override fun playTrack(song: Song, playlist: List<Song>) {
        val controller = mediaController ?: return
        val mediaItem = MediaItem.Builder()
            .setUri(song.contentUriString)
            .setMediaMetadata(
                MediaMetadata.Builder()
                    .setTitle(song.title)
                    .setArtist(song.artist)
                    .setAlbumTitle(song.album)
                    .build()
            )
            .setTag(song)
            .build()

        controller.setMediaItem(mediaItem)
        controller.prepare()
        controller.play()
    }

    override fun play() {
        mediaController?.play()
    }

    override fun pause() {
        mediaController?.pause()
    }

    override fun seekTo(positionMs: Long) {
        mediaController?.seekTo(positionMs)
    }

    override fun skipToNext() {
        mediaController?.seekToNext()
    }

    override fun skipToPrevious() {
        mediaController?.seekToPrevious()
    }

    override fun release() {
        progressTracker.stopPolling()
        controllerFuture?.let { MediaController.releaseFuture(it) }
    }
}
