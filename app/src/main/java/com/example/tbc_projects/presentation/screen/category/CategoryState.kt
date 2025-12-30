package com.example.tbc_projects.presentation.screen.category

import com.example.tbc_projects.presentation.screen.category.model.CategoryUi

data class CategoryState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val categories: List<CategoryUi> = emptyList(),
)