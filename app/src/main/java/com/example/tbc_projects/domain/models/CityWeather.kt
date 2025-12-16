package com.example.tbc_projects.domain.models

data class CityWeather(
    val id: String,
    val city: String,
    val country: String,
    val condition: String,
    val season: String,
    val temperature: Int,
    val humidity: Int,
    val lat: Double,
    val lng: Double
)