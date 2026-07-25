package com.sonymusic.app.core.lifecycle

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.media3.session.MediaController
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Lifecycle-aware observer for MediaController connection management.
 * Guarantees that MediaController instances are released synchronously on ON_STOP or ON_DESTROY
 * to prevent context leaks of Activity or View instances via Media3 callback delegates.
 */
@Singleton
class MediaControllerLifecycleObserver @Inject constructor() : DefaultLifecycleObserver {

    @Volatile
    private var activeController: MediaController? = null
    private var releaseListener: (() -> Unit)? = null

    fun bindController(controller: MediaController?, onRelease: (() -> Unit)? = null) {
        releaseActiveController()
        this.activeController = controller
        this.releaseListener = onRelease
    }

    override fun onStop(owner: LifecycleOwner) {
        releaseActiveController()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        releaseActiveController()
        runCatching {
            owner.lifecycle?.removeObserver(this)
        }
    }

    @Synchronized
    fun releaseActiveController() {
        activeController?.let { controller ->
            runCatching {
                controller.release()
            }
            activeController = null
        }
        releaseListener?.invoke()
        releaseListener = null
    }

    fun isControllerBound(): Boolean = activeController != null
}
