package com.example.homework3.data.repository.clothing

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.clothing.toDomain
import com.example.homework3.data.remote.service.clothing.ClothingService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.clothing.ClothingResponse
import com.example.homework3.domain.repository.clothing.ClothingRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ClothingRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val clothesService: ClothingService,

    ) : ClothingRepository {
    override fun getClothes(): Flow<Resource<ClothingResponse>> {
        return handleResponse.safeApiCall {
            clothesService.getClothes()
        }.asResource {
            it.toDomain()
        }
    }
}