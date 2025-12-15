package com.example.tbc_projects.presentation.screen.map_fragment

import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel

sealed interface MapEvent {
    object ScreenOpened : MapEvent
    object ShowAllLocationsClicked : MapEvent
    data class MarkerClicked(val location: LocationUiModel) : MapEvent
}