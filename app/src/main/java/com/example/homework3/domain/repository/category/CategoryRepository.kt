package com.example.homework3.domain.repository.category

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.category.CategoryResponse
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getCategories(): Flow<Resource<CategoryResponse>>
}