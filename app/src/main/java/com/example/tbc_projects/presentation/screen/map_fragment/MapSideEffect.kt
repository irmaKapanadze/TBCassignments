package com.example.tbc_projects.presentation.screen.map_fragment

import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel

sealed interface MapSideEffect {
    data class MoveCameraToBounds(val locations: List<LocationUiModel>) : MapSideEffect
    data class OpenLocationBottomSheet(val location: LocationUiModel) : MapSideEffect
    data class ShowError(val message: String) : MapSideEffect
}