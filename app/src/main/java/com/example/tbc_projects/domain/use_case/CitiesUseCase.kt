package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.CityWeather
import com.example.tbc_projects.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CitiesUseCase @Inject constructor(
    private val repository: CityRepository,
) {
    operator fun invoke(): Flow<Resource<List<CityWeather>>> {
        return repository.getCities()
    }
}