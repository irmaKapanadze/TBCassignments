package com.example.tbc_projects.domain.repository

import com.example.tbc_projects.domain.models.Garment

interface ClothesRepository {
    suspend fun getClothes(): List<Garment>
}