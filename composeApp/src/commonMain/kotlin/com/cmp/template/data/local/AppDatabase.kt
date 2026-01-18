package com.cmp.template.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [UserEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}

// Platform specific database builder provider
// In Android it will need a Context, often handled via Koin or a Factory
