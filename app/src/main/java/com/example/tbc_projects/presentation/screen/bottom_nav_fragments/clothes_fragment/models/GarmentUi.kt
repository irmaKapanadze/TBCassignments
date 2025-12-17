package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models

data class GarmentUi(
    val id: String,
    val title: String,
    val imageUrl: String?,
    val description: String,
    val minTemp: Int,
    val maxTemp: Int,
    val isAccessory: Boolean
)