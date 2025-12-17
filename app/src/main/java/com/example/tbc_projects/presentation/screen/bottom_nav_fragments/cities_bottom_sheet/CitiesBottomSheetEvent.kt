package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_bottom_sheet

import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models.CityWeatherUi

sealed interface CitiesBottomSheetEvent {
    data class Initialize(val city: CityWeatherUi) : CitiesBottomSheetEvent
    object CloseClicked : CitiesBottomSheetEvent
}
