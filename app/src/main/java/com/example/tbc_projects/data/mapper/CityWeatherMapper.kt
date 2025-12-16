package com.example.tbc_projects.data.mapper

import com.example.tbc_projects.data.models.CityWeatherDto
import com.example.tbc_projects.data.local.entity.CityWeatherEntity
import com.example.tbc_projects.domain.models.CityWeather

fun CityWeatherEntity.toDomain() = CityWeather(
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

fun CityWeatherDto.toEntity() = CityWeatherEntity(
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