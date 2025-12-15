package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.models.GarmentDto
import com.example.tbc_projects.domain.models.Category
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.models.Gender
import com.example.tbc_projects.domain.models.Season
import com.example.tbc_projects.domain.models.Style
import com.example.tbc_projects.domain.models.Weather

fun GarmentDto.toDomain(): Garment {
    return Garment(
        id = id,
        title = title,
        category = Category.valueOf(category.uppercase()),
        subcategory = subcategory,
        gender = Gender.valueOf(gender.uppercase()),
        minTemp = minTemp,
        maxTemp = maxTemp,
        season = season.map { Season.valueOf(it.uppercase()) },
        weather = weather.map { Weather.valueOf(it.uppercase()) },
        style = style.map { Style.valueOf(it.uppercase()) },
        imageUrls = imageUrls,
        isAccessory = isAccessory
    )
}

fun List<GarmentDto>.toDomain(): List<Garment> = map { it.toDomain() }
