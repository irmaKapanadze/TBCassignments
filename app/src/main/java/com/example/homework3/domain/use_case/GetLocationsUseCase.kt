package com.example.homework3.domain.use_case

import com.example.homework3.data.network.mapper.toDomain
import com.example.homework3.domain.models.Location
import com.example.homework3.domain.repository.LocationRepository
import javax.inject.Inject

class GetLocationsUseCase @Inject constructor(
    private val repository: LocationRepository,
) {
    suspend operator fun invoke(): List<Location> {
        return repository.getLocations().map { it.toDomain() }
    }
}