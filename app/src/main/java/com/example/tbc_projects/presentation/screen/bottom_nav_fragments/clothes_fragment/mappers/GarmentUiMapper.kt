package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.mappers

import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.clothes_fragment.models.GarmentUi

fun Garment.toUi(): GarmentUi {
    return GarmentUi(
        id = id,
        title = title,
        imageUrl = imageUrls,
        description = description,
        minTemp = minTemp,
        maxTemp = maxTemp,
        isAccessory = isAccessory
    )
}

fun List<Garment>.toUi(): List<GarmentUi> =
    map { it.toUi() }
