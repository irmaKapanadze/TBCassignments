package com.example.homework3.data

import com.example.homework3.data.remote.model.category.CategoryDto
import com.example.homework3.domain.model.category.Category

fun CategoryDto.toDomain(): Category {
    return Category(
        this.id,
        this.name,
        this.emoji
    )
}