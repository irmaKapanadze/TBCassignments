package com.example.homework3.domain.usecase.category

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.category.CategoryResponse
import com.example.homework3.domain.repository.category.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(): Flow<Resource<CategoryResponse>>{
        return repository.getCategories()
    }
}