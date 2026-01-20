package com.example.homework3.data.remote.model.clothing

import kotlinx.serialization.Serializable

@Serializable
data class ClothingResponseDto(
    val clothes: List<ClothingDto>,
)
