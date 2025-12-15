package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.models.LocationDto
import com.example.tbc_projects.domain.models.Location

fun LocationDto.toDomain() = Location(
    id = id,
    title = title,
    description = description,
    latitude = latitude,
    longitude = longitude,
    imageUrl = imageUrl
)

fun List<LocationDto>.toDomain(): List<Location> = map { it.toDomain() }

