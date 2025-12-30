package com.example.tbc_projects.presentation.screen.category.mapper

import com.example.tbc_projects.domain.model.Category
import com.example.tbc_projects.presentation.screen.category.model.CategoryUi

fun Category.toPresentation(): CategoryUi =
    CategoryUi(
        id = id,
        name = name,
        depth = depth,
        children = children.map { it.toPresentation() }
    )
