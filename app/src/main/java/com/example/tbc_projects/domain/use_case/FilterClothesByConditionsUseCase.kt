package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.models.Category
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.models.Gender
import com.example.tbc_projects.domain.models.Season
import com.example.tbc_projects.domain.models.Style
import com.example.tbc_projects.domain.models.Weather

class FilterGarmentsByConditionsUseCase {
    operator fun invoke(
        garments: List<Garment>,
        gender: Gender,
        temperature: Int,
        season: Season,
        weather: Weather,
        style: Style
    ): Map<Category, List<Garment>> {
        return garments
            .filter { it.gender == gender }
            .filter { temperature in it.minTemp..it.maxTemp }
            .filter { it.season.contains(season) }
            .filter { it.weather.contains(weather) }
            .filter { it.style.contains(style) }
            .groupBy { it.category }
    }
}
