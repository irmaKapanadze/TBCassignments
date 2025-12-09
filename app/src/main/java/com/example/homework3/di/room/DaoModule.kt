package com.example.homework3.di.room

import android.content.Context
import androidx.room.Room
import com.example.homework3.data.room.dao.PostsDao
import com.example.homework3.data.room.dao.StoriesDao
import com.example.homework3.data.room.database.DatabaseClass
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): DatabaseClass =
        Room.databaseBuilder(
            context,
            DatabaseClass::class.java,
            "app_db"
        ).build()

    @Provides
    @Singleton
    fun providePostsDao(db: DatabaseClass): PostsDao = db.postsDao()

    @Provides
    @Singleton
    fun provideStoriesDao(db: DatabaseClass): StoriesDao = db.storiesDao()
}