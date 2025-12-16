package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.local.dao.CityWeatherDao
import com.example.tbc_projects.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_projects.domain.models.CityWeather
import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.map
import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.data.mapper.toEntity
import com.example.tbc_projects.data.remote.CityRemoteDataSource
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow

class CityRepositoryImpl @Inject constructor(
    private val cityDao: CityWeatherDao,
    private val remoteDataSource: CityRemoteDataSource
) : CityRepository {
    override fun getCities(): Flow<Resource<List<CityWeather>>> = flow {
        emit(Resource.Loader(true))
        cityDao.observeCities()
            .map { entities ->
                entities.map { it.toDomain() }
            }
            .collect { cities ->
                emit(Resource.Success(cities))
            }
    }.catch { throwable ->
        emit(
            Resource.Error(
                throwable.message ?: "Error loading cities"
            )
        )
    }
    override suspend fun syncCities() {
        val remoteDtos = remoteDataSource.fetchCities()
        cityDao.insertAll(remoteDtos.map { it.toEntity() })
    }
}
