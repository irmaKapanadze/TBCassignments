package com.example.tbc_projects.data.models

data class GarmentDto(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val subcategory: String? = null,
    val gender: String = "",
    val minTemp: Int = 0,
    val maxTemp: Int = 0,
    val season: List<String> = emptyList(),
    val weather: List<String> = emptyList(),
    val style: List<String> = emptyList(),
    val image: String = "",
    val description: String = "",
    val isAccessory: Boolean = false
)
