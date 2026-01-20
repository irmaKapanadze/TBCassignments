package com.example.homework3.data.remote.mapper.category


import com.example.homework3.data.remote.model.category.CategoryResponseDto
import com.example.homework3.domain.model.category.CategoryResponse

fun CategoryResponseDto.toCategoryDomain(): CategoryResponse {
    return CategoryResponse(
        this.categories.map {
            it.toDomain()
        }
    )
}