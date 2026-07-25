package com.sonymusic.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sonymusic.app.data.local.dao.PlaylistDao
import com.sonymusic.app.data.local.entity.FavoriteSongEntity
import com.sonymusic.app.data.local.entity.PlaylistEntity
import com.sonymusic.app.data.local.entity.PlaylistSongCrossRef
import com.sonymusic.app.data.local.entity.RecentlyPlayedEntity

@Database(
    entities = [
        BaseEntity::class,
        PlaylistEntity::class,
        PlaylistSongCrossRef::class,
        FavoriteSongEntity::class,
        RecentlyPlayedEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun playlistDao(): PlaylistDao
}
