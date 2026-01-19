package com.example.homework3.data.remote.model.category

import kotlinx.serialization.Serializable

@Serializable
data class CategoryResponseDto (
    var categories: List<CategoryDto>
)