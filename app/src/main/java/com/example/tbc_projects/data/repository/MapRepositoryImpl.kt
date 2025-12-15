package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.common.HandleResponse
import com.example.tbc_projects.data.services.LocationService
import com.example.tbc_projects.domain.repository.MapRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.domain.models.Location
import kotlinx.coroutines.flow.map

class MapRepositoryImpl @Inject constructor(
    private val service: LocationService,
    private val handleResponse: HandleResponse,
) : MapRepository {

    override fun getLocations(): Flow<Resource<List<Location>>> {
        return handleResponse
            .safeApiCall { service.getLocations() }
            .map { resource ->
                when (resource) {
                    is Resource.Success ->
                        Resource.Success(resource.data.toDomain())

                    is Resource.Error -> resource
                    is Resource.Loader -> resource
                }
            }
    }
}
