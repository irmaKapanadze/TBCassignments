package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models

import com.example.tbc_projects.domain.models.Category

data class CategoryUi(
    val category: Category,
    val title: String,
    val isSelected: Boolean
)