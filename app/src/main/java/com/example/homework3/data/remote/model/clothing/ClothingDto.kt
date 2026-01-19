package com.example.homework3.data.remote.model.clothing

import kotlinx.serialization.Serializable

@Serializable
data class ClothingDto(
    val id: Int,
    val name: String,
    val price: Double,
    val image: String,
    val category: String
)