package com.sonymusic.app.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "base_system_table")
data class BaseEntity(
    @PrimaryKey val id: Long = 1
)
