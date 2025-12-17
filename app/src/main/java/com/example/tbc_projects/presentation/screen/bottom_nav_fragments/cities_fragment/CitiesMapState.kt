package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment

import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models.CityWeatherUi

data class CitiesMapState(
    val isLoading: Boolean = false,
    val cities: List<CityWeatherUi> = emptyList(),
    val selectedCity: CityWeatherUi? = null,
    val cameraLat: Double? = null,
    val cameraLng: Double? = null,
    val zoom: Float = 12f
)