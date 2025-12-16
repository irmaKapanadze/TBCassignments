package com.example.tbc_projects.data.models

data class CityWeatherDto(
    val id: String = "",
    val city: String = "",
    val country: String = "",
    val condition: String = "",
    val season: String = "",
    val temperature: Int = 0,
    val humidity: Int = 0,
    val lat: Double = 0.0,
    val lng: Double = 0.0
)