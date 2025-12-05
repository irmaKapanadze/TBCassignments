package com.example.homework3.data.network.repositories

import com.example.homework3.data.network.models.LocationDto
import com.example.homework3.data.network.services.ApiService
import com.example.homework3.domain.repository.LocationRepository
import javax.inject.Inject

class LocationRepositoryImpl @Inject constructor(
    private val service: ApiService,
) : LocationRepository {
    override suspend fun getLocations(): List<LocationDto> {
        return service.getCards()
    }
}