package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.RequestLogInDto
import com.example.homework3.data.network.models.ResponseLogInDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LogInService {
    @POST(value = "login")
    suspend fun login(
        @Body request: RequestLogInDto
    ): Response<ResponseLogInDto>
}