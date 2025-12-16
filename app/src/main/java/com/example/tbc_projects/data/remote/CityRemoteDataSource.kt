package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.models.CityWeatherDto
import com.example.tbc_projects.data.services.FirebaseCityService
import javax.inject.Inject

interface CityRemoteDataSource {
    suspend fun fetchCities(): List<CityWeatherDto>
}