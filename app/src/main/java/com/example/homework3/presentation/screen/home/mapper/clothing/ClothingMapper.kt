package com.example.homework3.presentation.screen.home.mapper.clothing

import com.example.homework3.domain.model.clothing.Clothing
import com.example.homework3.presentation.screen.home.model.clothing.ClothingUi

fun Clothing.toUi(): ClothingUi {
    return ClothingUi(
        this.id,
        this.name,
        this.price,
        this.image,
        this.category
    )
}

fun List<Clothing>.toUi(): List<ClothingUi> {
    return this.map {
        it.toUi()
    }
}