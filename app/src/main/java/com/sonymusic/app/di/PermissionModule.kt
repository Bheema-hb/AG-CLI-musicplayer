package com.sonymusic.app.di

import android.content.Context
import android.os.Build
import com.sonymusic.app.core.permission.PermissionManager
import com.sonymusic.app.core.permission.PermissionManagerContract
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PermissionModule {

    @Provides
    @Singleton
    fun providePermissionManager(
        @ApplicationContext context: Context
    ): PermissionManagerContract {
        return PermissionManager(
            context = context,
            sdkIntProvider = { Build.VERSION.SDK_INT }
        )
    }
}
