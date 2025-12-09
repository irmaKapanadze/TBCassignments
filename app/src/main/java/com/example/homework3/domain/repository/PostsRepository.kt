package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.Post
import kotlinx.coroutines.flow.Flow

interface PostsRepository {
    fun getPosts(): Flow<Resource<List<Post>>>
}