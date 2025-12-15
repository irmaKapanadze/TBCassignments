package com.example.tbc_projects.presentation.screen.map_fragment.mapper

import com.example.tbc_projects.domain.models.Location
import com.example.tbc_projects.presentation.screen.map_fragment.models.LocationUiModel

fun Location.toPresentation(): LocationUiModel =
    LocationUiModel(
        id = id,
        title = title,
        description = description,
        latitude = latitude,
        longitude = longitude,
        imageUrl = imageUrl
    )

fun List<Location>.toUi(): List<LocationUiModel> =
    map { it.toPresentation() }