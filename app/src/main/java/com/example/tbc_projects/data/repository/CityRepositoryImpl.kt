package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.common.ResponseHandler
import com.example.tbc_projects.data.local.room.dao.CityWeatherDao
import com.example.tbc_projects.domain.repository.CityRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.tbc_projects.domain.models.CityWeather
import com.example.tbc_projects.domain.common.Resource
import kotlinx.coroutines.flow.map
import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.data.mapper.toEntity
import com.example.tbc_projects.data.remote.CityRemoteDataSource
import com.example.tbc_projects.domain.storage.TemperatureStorage
import kotlinx.coroutines.flow.flow

class CityRepositoryImpl @Inject constructor(
    private val cityDao: CityWeatherDao,
    private val remoteDataSource: CityRemoteDataSource,
    private val responseHandler: ResponseHandler,
    private val temperatureStorage: TemperatureStorage
) : CityRepository {

    override fun getCities(): Flow<Resource<List<CityWeather>>> = flow {
        responseHandler.safeCall {
            remoteDataSource.fetchCities()
        }.collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    cityDao.insertAll(resource.data.toEntity())
                }

                is Resource.Error -> {
                    emit(resource)
                }

                is Resource.Loader -> {
                    emit(resource)
                }
            }
        }

        cityDao.observeCities()
            .map { entities -> entities.map { it.toDomain() } }
            .collect { cities ->
                emit(Resource.Success(cities))
            }
    }

    override suspend fun syncCities() {
        val remoteDtos = remoteDataSource.fetchCities()
        cityDao.insertAll(remoteDtos.toEntity())
    }

    override suspend fun saveSelectedCityTemperature(temp: Int) {
        temperatureStorage.saveTemperature(temp)
    }

    override suspend fun clearSelectedCity() {
        temperatureStorage.clear()
    }

}

