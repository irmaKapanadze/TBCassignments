package com.example.homework3.domain.usecase.post

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.post.Post
import com.example.homework3.domain.repository.post.PostRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PostUseCase @Inject constructor(private val repository: PostRepository) {
    operator fun invoke(): Flow<Resource<List<Post>>> {
        return repository.getPosts()
    }
}