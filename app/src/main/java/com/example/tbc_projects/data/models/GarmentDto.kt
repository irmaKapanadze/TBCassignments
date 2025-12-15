package com.example.tbc_projects.data.models

import com.example.tbc_projects.domain.models.Category
import com.example.tbc_projects.domain.models.Gender
import com.example.tbc_projects.domain.models.Season
import com.example.tbc_projects.domain.models.Style
import com.example.tbc_projects.domain.models.Weather

data class GarmentDto(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val subcategory: String = "",
    val gender: String = "",
    val minTemp: Int = 0,
    val maxTemp: Int = 0,
    val season: List<String> = emptyList(),
    val weather: List<String> = emptyList(),
    val style: List<String> = emptyList(),
    val imageUrls: List<String> = emptyList(),
    val isAccessory: Boolean = false
)