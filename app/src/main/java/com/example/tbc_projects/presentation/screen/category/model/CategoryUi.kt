package com.example.tbc_projects.presentation.screen.category.model

data class CategoryUi(
    val id: String,
    val name: String,
    val children: List<CategoryUi>,
    val depth: Int,
)
