package com.example.homework3.presentation.screen.home_fragment

import com.example.homework3.domain.models.Location

data class LocationsUiState(
    val isLoading: Boolean = true,
    val locations: List<Location> = emptyList(),
    val error: String? = null,
)

