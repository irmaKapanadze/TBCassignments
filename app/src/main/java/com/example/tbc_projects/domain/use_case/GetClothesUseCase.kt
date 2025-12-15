package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.common.Resource
import com.example.tbc_projects.domain.models.Garment
import com.example.tbc_projects.domain.repository.ClothesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetClothesUseCase(
    private val repository: ClothesRepository
) {
    operator fun invoke(): Flow<Resource<List<Garment>>> = flow {
        emit(Resource.Loader(isLoading = true))
        try {
            val garments = repository.getClothes()
            emit(Resource.Success(data = garments))
        } catch (e: Exception) {
            emit(
                Resource.Error(
                    errorMessage = e.message ?: "Failed to load garments"
                )
            )
        }
        emit(Resource.Loader(isLoading = false))
    }
}