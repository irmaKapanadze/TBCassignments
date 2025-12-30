package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.common.Error
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.common.Resource.*
import com.example.tbc_projects.domain.model.Category
import com.example.tbc_projects.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository,
) {
    operator fun invoke(query: String): Flow<Resource<List<Category>>> =
        repository.getCategories().map { resource ->
            when (resource) {

                is Success -> {
                    val flat = resource.data.flatten()

                    val filtered = if (query.isBlank()) {
                        flat
                    } else {
                        flat.filter {
                            it.name.contains(query, ignoreCase = true)
                        }
                    }

                    Success(filtered)
                }

                is Resource.Error -> resource
                is Loader -> resource
                is Error<*> -> Error(resource.errorMessage)
            }
        }

    private fun List<Category>.flatten(): List<Category> {
        val result = mutableListOf<Category>()

        fun traverse(list: List<Category>) {
            list.forEach { category ->
                result.add(category)
                traverse(category.children)
            }
        }

        traverse(this)
        return result
    }
}

