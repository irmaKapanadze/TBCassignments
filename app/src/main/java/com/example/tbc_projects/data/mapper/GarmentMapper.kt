package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.local.room.entity.GarmentEntity
import com.example.tbc_projects.data.models.GarmentDto

fun GarmentDto.toEntity(): GarmentEntity {
    return GarmentEntity(
        id = id,
        title = title,
        category = category,
        subcategory = subcategory,
        gender = gender,
        minTemp = minTemp,
        maxTemp = maxTemp,
        season = season,
        weather = weather,
        style = style,
        imageUrls = image,
        description = description,
        isAccessory = isAccessory
    )
}

fun List<GarmentDto>.toEntity(): List<GarmentEntity> =
    map { it.toEntity() }
