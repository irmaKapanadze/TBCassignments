package com.example.tbc_projects.data.local.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "garments")
data class GarmentEntity(
    @PrimaryKey val id: String,
    val title: String,
    val category: String,
    val subcategory: String?,
    val gender: String,
    val minTemp: Int,
    val maxTemp: Int,
    val season: List<String>,
    val weather: List<String>,
    val style: List<String>,
    val imageUrls: String,
    val description:String,
    val isAccessory: Boolean,
)