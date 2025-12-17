package com.example.tbc_projects.data.local.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cities")
data class CityWeatherEntity(
    @PrimaryKey val id: String,
    val city: String,
    val country: String,
    val condition: String,
    val season: String,
    val temperature: Int,
    val humidity: Int,
    val lat: Double,
    val lng: Double
)