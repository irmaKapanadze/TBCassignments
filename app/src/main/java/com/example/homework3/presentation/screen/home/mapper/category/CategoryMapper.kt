package com.example.homework3.presentation.screen.home.mapper.category

import com.example.homework3.domain.model.category.Category
import com.example.homework3.presentation.screen.home.model.category.CategoryUi

fun Category.toUi(): CategoryUi {
    return CategoryUi(
        this.id,
        this.name,
        this.emoji
    )
}

fun List<Category>.toUi(): List<CategoryUi> {
    return this.map {
        it.toUi()
    }
}