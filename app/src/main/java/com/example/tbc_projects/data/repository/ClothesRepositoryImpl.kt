package com.example.tbc_projects.data.repository

import com.example.tbc_projects.data.mapper.toDomain
import com.example.tbc_projects.data.remote.ClothesRemoteDataSource
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.repository.ClothesRepository
import javax.inject.Inject

class ClothesRepositoryImpl @Inject constructor(
    private val remoteDataSource: ClothesRemoteDataSource
) : ClothesRepository {

    override suspend fun getClothes(): List<Garment> {
        return remoteDataSource
            .getClothes()
            .toDomain()
    }
}