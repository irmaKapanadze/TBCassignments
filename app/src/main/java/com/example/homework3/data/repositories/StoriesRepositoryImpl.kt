package com.example.homework3.data.repositories

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.mappers.toDomain
import com.example.homework3.data.mappers.toEntity
import com.example.homework3.data.room.dao.StoriesDao
import com.example.homework3.data.services.StoriesService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.models.Story
import com.example.homework3.domain.repository.StoriesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class StoriesRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val service: StoriesService,
    private val dao: StoriesDao,
) : StoriesRepository {
    override fun getStories(): Flow<Resource<List<Story>>> = flow {
        emit(Resource.Loader(isLoading = true))
        handleResponse.safeApiCall {
            service.getStories()
        }.collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    val dtoList = resource.data
                    val entities = dtoList.map {
                        it.toEntity()
                    }
                    dao.deleteAllStories()
                    dao.insertStories(entities)
                    emit(Resource.Success(entities.map { it.toDomain() }))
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

