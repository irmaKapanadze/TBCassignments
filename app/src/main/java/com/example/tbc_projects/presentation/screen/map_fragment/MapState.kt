package com.example.tbc_projects.presentation.screen.map_fragment

import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel

data class MapState(
    val isLoading: Boolean = false,
    val locations: List<LocationUiModel> = emptyList(),
    val error: String? = null
)