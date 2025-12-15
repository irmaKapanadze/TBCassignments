package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.models.GarmentDto

interface ClothesRemoteDataSource {
    suspend fun getClothes(): List<GarmentDto>
}