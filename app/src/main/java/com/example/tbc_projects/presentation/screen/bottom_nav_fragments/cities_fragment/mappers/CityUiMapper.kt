package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.mappers

import com.example.tbc_projects.domain.models.CityWeather
import com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models.CityWeatherUi

fun CityWeather.toUi(): CityWeatherUi = CityWeatherUi(
    id = id,
    city = city,
    country = country,
    condition = condition,
    season = season,
    temperature = temperature,
    humidity = humidity,
    lat = lat,
    lng = lng
)