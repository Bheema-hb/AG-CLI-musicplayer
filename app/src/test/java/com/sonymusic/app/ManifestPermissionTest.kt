package com.sonymusic.app

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class ManifestPermissionTest {

    @Test
    fun `manifest declares READ_MEDIA_AUDIO and READ_EXTERNAL_STORAGE with maxSdkVersion 32`() {
        val manifestFile = File("src/main/AndroidManifest.xml")
        assertTrue("AndroidManifest.xml must exist", manifestFile.exists())

        val content = manifestFile.readText()

        assertTrue(
            "AndroidManifest.xml must declare READ_MEDIA_AUDIO",
            content.contains("android.permission.READ_MEDIA_AUDIO")
        )

        assertTrue(
            "AndroidManifest.xml must declare READ_EXTERNAL_STORAGE",
            content.contains("android.permission.READ_EXTERNAL_STORAGE")
        )

        assertTrue(
            "READ_EXTERNAL_STORAGE must have android:maxSdkVersion=\"32\"",
            content.contains("android:maxSdkVersion=\"32\"")
        )
    }
}
