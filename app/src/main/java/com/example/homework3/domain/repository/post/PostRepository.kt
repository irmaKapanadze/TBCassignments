package com.example.homework3.domain.repository.post

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.post.Post
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    fun getPosts(): Flow<Resource<List<Post>>>
}