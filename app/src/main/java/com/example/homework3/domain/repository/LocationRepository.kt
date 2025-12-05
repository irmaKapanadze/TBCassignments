package com.example.homework3.domain.repository

import com.example.homework3.data.network.models.LocationDto

interface LocationRepository {
    suspend fun getLocations(): List<LocationDto>
}