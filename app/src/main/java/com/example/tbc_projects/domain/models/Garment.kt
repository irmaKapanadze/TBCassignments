package com.example.tbc_projects.domain.models

data class Garment(
    val id: String,
    val title: String,
    val category: Category,
    val subcategory: String?,
    val gender: Gender,
    val minTemp: Int,
    val maxTemp: Int,
    val season: List<Season>,
    val weather: List<Weather>,
    val style: List<Style>,
    val imageUrls: String,
    val description:String,
    val isAccessory: Boolean
)