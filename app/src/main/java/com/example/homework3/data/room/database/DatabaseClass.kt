package com.example.homework3.data.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.homework3.data.room.dao.PostsDao
import com.example.homework3.data.room.dao.StoriesDao
import com.example.homework3.data.room.entity.StoriesEntity
import com.example.homework3.data.room.entity.PostsEntity
import com.example.homework3.util.ImagesConverter
@Database(
    entities = [
        StoriesEntity::class,
        PostsEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(ImagesConverter::class)
abstract class DatabaseClass : RoomDatabase() {
    abstract fun storiesDao(): StoriesDao
    abstract fun postsDao(): PostsDao
}