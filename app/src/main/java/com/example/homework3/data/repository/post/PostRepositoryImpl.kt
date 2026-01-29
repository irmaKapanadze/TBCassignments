package com.example.homework3.data.repository.post

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.post.toDomain
import com.example.homework3.data.remote.service.post.PostService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.post.Post
import com.example.homework3.domain.repository.post.PostRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val postService: PostService,
) : PostRepository {
    override fun getPosts(): Flow<Resource<List<Post>>> {
        return handleResponse.safeApiCall {
            postService.getPosts()
        }.asResource { list ->
            list.map {
                it.toDomain()
            }
        }
    }
}