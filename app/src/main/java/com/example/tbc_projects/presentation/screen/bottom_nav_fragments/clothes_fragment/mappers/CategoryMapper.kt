package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.mappers

import com.example.tbc_projects.domain.models.Category
import com.example.tbc_projects.presentation.util.displayName
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.CategoryUi

fun Category.toUi(
    isSelected: Boolean,
): CategoryUi {
    return CategoryUi(
        category = this,
        title = displayName(),
        isSelected = isSelected
    )
}