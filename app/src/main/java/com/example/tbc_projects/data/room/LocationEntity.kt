package com.example.tbc_projects.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey val id: String,
    val latitude: Double,
    val longitude: Double,
    val title: String,
    val imageUrl: String,
    val imagePath: String?
)