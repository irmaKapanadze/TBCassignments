package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.common.HandleResponse
import com.example.tbc_projects.data.remote.service.CategoryService
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.model.Category
import com.example.tbc_projects.data.remote.mapper.toDomain
import com.example.tbc_projects.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val service: CategoryService,
    private val handleResponse: HandleResponse,
) : CategoryRepository {
    override fun getCategories(): Flow<Resource<List<Category>>> {
        return handleResponse.safeApiCall {
            service.getCategories()
        }.map { resource ->
            when (resource) {
                is Resource.Success -> {
                    Resource.Success(
                        resource.data.map { it.toDomain() }
                    )
                }

                is Resource.Error -> {
                    Resource.Error(
                        errorMessage = resource.errorMessage
                    )
                }

                is Resource.Loader -> {
                    Resource.Loader(resource.isLoading)
                }

                else -> throw IllegalArgumentException("Invalid resource type")
            }
        }
    }
}