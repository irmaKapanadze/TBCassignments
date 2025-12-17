package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Garment
import kotlinx.coroutines.flow.Flow

interface ClothesRepository {
    fun getClothes(): Flow<Resource<List<Garment>>>
    suspend fun syncClothes()
    fun observeSelectedTemperature(): Flow<Int?>
}
