package com.example.homework3.data.room_database.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.homework3.data.room_database.dao.UserDao
import com.example.homework3.data.room_database.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}