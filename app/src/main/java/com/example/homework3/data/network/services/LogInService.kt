package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.LogInRequestDto
import com.example.homework3.data.network.models.LogInResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LogInService {
    @POST(value = "login")
    suspend fun login(
        @Body request: LogInRequestDto
    ): Response<LogInResponseDto>
}