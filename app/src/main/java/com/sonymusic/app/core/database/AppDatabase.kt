package com.sonymusic.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sonymusic.app.core.database.dao.PlaybackStateDao
import com.sonymusic.app.core.database.entity.PlaybackStateEntity

@Database(
    entities = [
        BaseEntity::class,
        PlaybackStateEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun playbackStateDao(): PlaybackStateDao
}
