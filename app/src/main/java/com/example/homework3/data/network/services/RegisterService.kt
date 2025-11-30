package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.RegisterRequestDto
import com.example.homework3.data.network.models.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST(value = "register")
    suspend fun register(
        @Body request: RegisterRequestDto
    ): Response<RegisterResponseDto>
}