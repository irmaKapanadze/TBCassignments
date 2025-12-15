package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models

data class ClothesModel(
    val id: String = "",
    val name: String = "",
    val gender: String="",
    val category: String = "",
    val weather: List<String> = emptyList(),
    val temperature_min: Int = 0,
    val temperature_max: Int = 0,
    val activity: String = "",
    val formality: String = "",
    val description:String=""
)