package com.example.homework3.data.remote.model.clothing

import com.example.homework3.domain.model.category.CategoryResponse
import kotlinx.serialization.Serializable

@Serializable
data class ClothingResponseDto(
    val clothes: List<ClothingDto>,
)
