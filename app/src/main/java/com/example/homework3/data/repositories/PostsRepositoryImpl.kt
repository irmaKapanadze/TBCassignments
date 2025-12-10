package com.example.homework3.data.repositories

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.mappers.toDomain
import com.example.homework3.data.mappers.toEntity
import com.example.homework3.data.room.dao.PostsDao
import com.example.homework3.data.services.PostsService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.repository.PostsRepository
import kotlinx.coroutines.flow.Flow
import com.example.homework3.domain.models.Post
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PostsRepositoryImpl @Inject constructor(
    private val service: PostsService,
    private val handleResponse: HandleResponse,
    private val dao: PostsDao,
) : PostsRepository {

    override fun getPosts(): Flow<Resource<List<Post>>> = flow {
        emit(Resource.Loader(true))
        handleResponse.safeApiCall { service.getPosts() }
            .collect { resource ->
                when (resource) {
                    is Resource.Success -> {
                        val dtoList = resource.data
                        val entities = dtoList.map { it.toEntity() }
                        dao.deleteAllPosts()
                        dao.insertPosts(entities)
                        emit(
                            Resource.Success(
                                entities.map { it.toDomain() }
                            )
                        )
                    }

                    is Resource.Error -> {
                        emit(Resource.Error(resource.errorMessage))
                    }

                    is Resource.Loader -> {
                        emit(Resource.Loader(resource.isLoading))
                    }
                }
            }
        emit(Resource.Loader(false))
    }
}