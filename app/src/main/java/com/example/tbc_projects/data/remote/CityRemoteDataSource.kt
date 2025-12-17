package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.models.CityWeatherDto

interface CityRemoteDataSource {
    suspend fun fetchCities(): List<CityWeatherDto>
}