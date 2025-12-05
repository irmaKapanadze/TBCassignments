package com.example.homework3.data.network.mapper

import com.example.homework3.data.network.models.LocationDto
import com.example.homework3.domain.models.Location

fun LocationDto.toDomain() = Location(
    title = title,
    image = image,
    location = location,
    altitude = altitude_m,
    stars = stars
)