package com.example.homework3.data.remote.service.clothing

import com.example.homework3.data.remote.model.clothing.ClothingResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface ClothingService {
    @GET("clothes")
    suspend fun getClothes(): Response<ClothingResponseDto>
}