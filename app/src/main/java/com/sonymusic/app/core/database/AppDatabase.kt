package com.sonymusic.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [BaseEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase()
