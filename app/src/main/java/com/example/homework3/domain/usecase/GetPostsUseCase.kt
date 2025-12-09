package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.Post
import com.example.homework3.domain.repository.PostsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(private val repository: PostsRepository) {
    operator fun invoke(): Flow<Resource<List<Post>>> {
        return repository.getPosts()
    }
}