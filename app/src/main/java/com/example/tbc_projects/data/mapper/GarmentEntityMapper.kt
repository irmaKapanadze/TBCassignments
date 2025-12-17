package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.local.room.entity.GarmentEntity
import com.example.tbc_projects.domain.models.Garment

fun GarmentEntity.toDomain(): Garment {
    return Garment(
        id = id,
        title = title,
        category = category.toCategory(),
        subcategory = subcategory,
        gender = gender.toGender(),
        minTemp = minTemp,
        maxTemp = maxTemp,
        season = season.mapNotNull { it.toSeason() },
        weather = weather.mapNotNull { it.toWeather() },
        style = style.mapNotNull { it.toStyle() },
        imageUrls = imageUrls,
        isAccessory = isAccessory,
        description = description
    )
}

fun List<GarmentEntity>.toDomain(): List<Garment> =
    map { it.toDomain() }