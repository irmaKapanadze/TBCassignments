package com.example.homework3.presentation.screen

import com.example.homework3.domain.models.Location

data class LocationsUiState(
    val isLoading: Boolean = true,
    val locations: List<Location> = emptyList(),
    val error: String? = null
)

