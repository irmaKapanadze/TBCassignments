package com.example.homework3.presentation.screen.home.mapper

import com.example.homework3.domain.model.Tour
import com.example.homework3.presentation.screen.home.model.TourUi

fun Tour.toUi(): TourUi {
    return TourUi(
        this.title,
        this.location,
        this.number,
        this.photo,
        this.price,
        this.stars
    )
}