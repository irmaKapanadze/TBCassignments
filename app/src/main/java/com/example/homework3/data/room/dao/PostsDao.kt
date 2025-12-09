package com.example.homework3.data.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.homework3.data.room.entity.PostsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostsDao {
    @Query("SELECT * FROM posts")
    fun getPosts(): Flow<List<PostsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts: List<PostsEntity>)

    @Query("DELETE FROM posts")
    suspend fun deleteAllPosts()
}