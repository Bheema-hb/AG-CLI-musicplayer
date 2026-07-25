package com.sonymusic.app.presentation.common

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.State
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.StateFlow

/**
 * Utility extensions for lifecycle-aware state collection and automatic resource disposal
 * in Jetpack Compose UI layouts.
 */
object LifecycleUtils {

    /**
     * Collects a StateFlow as State in a lifecycle-aware manner, pausing collection
     * when the host screen drops below STARTED state.
     */
    @Composable
    fun <T> rememberStateWithLifecycle(
        stateFlow: StateFlow<T>,
        minActiveState: Lifecycle.State = Lifecycle.State.STARTED
    ): State<T> {
        return stateFlow.collectAsStateWithLifecycle(
            minActiveState = minActiveState
        )
    }

    /**
     * Binds a resource lifecycle action to the composable host. Automatically executes
     * cleanup when the composable leaves the Composition or lifecycle drops below STOPPED.
     */
    @Composable
    fun BindLifecycleResource(
        onStart: () -> Unit,
        onStop: () -> Unit,
        lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current
    ) {
        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    Lifecycle.Event.ON_START -> onStart()
                    Lifecycle.Event.ON_STOP -> onStop()
                    else -> {}
                }
            }
            lifecycleOwner.lifecycle.addObserver(observer)

            onDispose {
                lifecycleOwner.lifecycle.removeObserver(observer)
                onStop()
            }
        }
    }
}
