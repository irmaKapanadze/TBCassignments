package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.services.FirebaseCityService
import javax.inject.Inject
import com.example.tbc_projects.data.models.CityWeatherDto

class CityRemoteDataSourceImpl @Inject constructor(
    private val service: FirebaseCityService,
) : CityRemoteDataSource {
    override suspend fun fetchCities(): List<CityWeatherDto> {
        return service.fetchCities()
    }
}