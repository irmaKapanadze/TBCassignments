package com.example.homework3.domain.repository.clothing

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.clothing.ClothingResponse
import kotlinx.coroutines.flow.Flow

interface ClothingRepository {
    fun getClothes(): Flow<Resource<ClothingResponse>>
}