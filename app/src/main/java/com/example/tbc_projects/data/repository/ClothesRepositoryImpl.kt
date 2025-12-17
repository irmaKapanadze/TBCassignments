package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.common.ResponseHandler
import com.example.tbc_projects.data.local.room.dao.GarmentDao
import com.example.tbc_projects.data.remote.ClothesRemoteDataSource
import com.example.tbc_projects.data.mapper.toEntity
import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.repository.ClothesRepository
import com.example.tbc_projects.domain.storage.TemperatureStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ClothesRepositoryImpl @Inject constructor(
    private val api: ClothesRemoteDataSource,
    private val garmentDao: GarmentDao,
    private val responseHandler: ResponseHandler,
    private val temperatureStorage: TemperatureStorage
) : ClothesRepository {
    override fun getClothes(): Flow<Resource<List<Garment>>> = flow {
        responseHandler.safeCall {
            api.getClothes()
        }.collect { resource ->
            when (resource) {
                is Resource.Success -> {
                    garmentDao.insertGarments(
                        resource.data.toEntity()
                    )
                }

                is Resource.Error -> {
                    emit(resource)
                }

                is Resource.Loader -> {
                    emit(resource)
                }
            }
        }
        garmentDao.getAllGarments()
            .map { entities -> entities.toDomain() }
            .collect { garments ->
                emit(Resource.Success(garments))
            }
    }

    override suspend fun syncClothes() {
        val remoteDtos = api.getClothes()
        garmentDao.insertGarments(remoteDtos.toEntity())
    }

    override fun observeSelectedTemperature(): Flow<Int?> =
     temperatureStorage.temperatureFlow
}
