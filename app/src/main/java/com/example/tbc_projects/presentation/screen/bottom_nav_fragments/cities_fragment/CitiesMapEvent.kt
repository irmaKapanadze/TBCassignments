package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment

sealed interface CitiesMapEvent {
    object ScreenOpened : CitiesMapEvent
    data class CitySelected(val cityId: String) : CitiesMapEvent
}