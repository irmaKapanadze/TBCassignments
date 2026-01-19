package com.example.homework3.domain.usecase.clothes

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.clothing.ClothingResponse
import com.example.homework3.domain.repository.clothing.ClothingRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ClothesUseCase @Inject constructor(private val repository: ClothingRepository) {
    operator fun invoke(): Flow<Resource<ClothingResponse>> {
        return repository.getClothes()
    }
}