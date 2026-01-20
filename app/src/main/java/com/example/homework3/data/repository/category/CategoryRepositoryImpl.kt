package com.example.homework3.data.repository.category

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.service.category.CategoryService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.category.CategoryResponse
import com.example.homework3.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import com.example.homework3.data.remote.mapper.category.toCategoryDomain
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val categoryService: CategoryService
) : CategoryRepository{
    override fun getCategories(): Flow<Resource<CategoryResponse>> {
        return handleResponse.safeApiCall{
            categoryService.getCategories()
        }.asResource {
            it.toCategoryDomain()
        }
    }

}