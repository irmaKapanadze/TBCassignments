package com.example.homework3.data.remote.mapper

import com.example.homework3.data.remote.model.TourDto
import com.example.homework3.domain.model.Tour

fun TourDto.toDomain(): Tour {
    return Tour(
        this.title,
        this.location,
        this.number,
        this.photo,
        this.price,
        this.stars
    )
}