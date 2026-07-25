package com.sonymusic.app.core.lifecycle

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Global application lifecycle observer tracking foreground/background transitions
 * and notifying registered components to adjust memory usage.
 */
@Singleton
class AppLifecycleObserver @Inject constructor() : DefaultLifecycleObserver {

    private val _isForeground = MutableStateFlow(false)
    val isForeground: StateFlow<Boolean> = _isForeground.asStateFlow()

    private val registeredCleanups = mutableListOf<() -> Unit>()

    override fun onStart(owner: LifecycleOwner) {
        _isForeground.value = true
    }

    override fun onStop(owner: LifecycleOwner) {
        _isForeground.value = false
        executeCleanups()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        _isForeground.value = false
        executeCleanups()
        registeredCleanups.clear()
    }

    fun registerCleanupOnStop(cleanupAction: () -> Unit) {
        synchronized(registeredCleanups) {
            registeredCleanups.add(cleanupAction)
        }
    }

    fun unregisterCleanupOnStop(cleanupAction: () -> Unit) {
        synchronized(registeredCleanups) {
            registeredCleanups.remove(cleanupAction)
        }
    }

    private fun executeCleanups() {
        synchronized(registeredCleanups) {
            registeredCleanups.forEach { action ->
                runCatching { action() }
            }
        }
    }
}
