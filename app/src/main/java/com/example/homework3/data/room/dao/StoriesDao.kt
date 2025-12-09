package com.example.homework3.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.homework3.data.room.entity.StoriesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StoriesDao {
    @Query("SELECT * FROM stories")
    fun getStories(): Flow<List<StoriesEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStories(posts: List<StoriesEntity>)

    @Query("DELETE FROM stories")
    suspend fun deleteAllStories()
}