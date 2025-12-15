package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.common.AppError
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Location
import com.example.tbc_projects.domain.repository.MapRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetLocationsUseCase @Inject constructor(
    private val repository: MapRepository,
) {

    operator fun invoke(): Flow<Resource<List<Location>>> {
        return repository.getLocations().map { resource ->
            when (resource) {

                is Resource.Success -> {
                    val locations = resource.data

                    when {
                        locations.isEmpty() ->
                            Resource.Error(AppError.State)

                        else ->
                            Resource.Success(locations)
                    }
                }

                is Resource.Error -> resource
                is Resource.Loader -> resource
            }
        }
    }
}