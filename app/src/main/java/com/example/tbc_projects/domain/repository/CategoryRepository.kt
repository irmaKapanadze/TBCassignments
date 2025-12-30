package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    fun getCategories(): Flow<Resource<List<Category>>>
}
