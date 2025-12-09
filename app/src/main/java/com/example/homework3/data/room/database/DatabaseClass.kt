package com.example.homework3.data.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.homework3.data.room.dao.PostsDao
import com.example.homework3.data.room.dao.StoriesDao
import com.example.homework3.data.room.entity.StoriesEntity
import com.example.homework3.data.room.entity.PostsEntity

@Database(
    entities = [
        StoriesEntity::class,
        PostsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DatabaseClass : RoomDatabase() {
    abstract fun postsDao(): PostsDao
    abstract fun storiesDao(): StoriesDao
}