package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.CityWeather
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    fun getCities(): Flow<Resource<List<CityWeather>>>
    suspend fun syncCities()
    suspend fun saveSelectedCityTemperature(temp: Int)
    suspend fun clearSelectedCity()
}