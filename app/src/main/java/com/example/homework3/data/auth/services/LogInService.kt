package com.example.homework3.data.auth.services

import com.example.homework3.data.auth.models.RequestLogInDto
import com.example.homework3.data.auth.models.ResponseLogInDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LogInService {
    @Headers("x-api-key: reqres-free-v1")
    @POST(value="login")
    suspend fun login(
        @Body request: RequestLogInDto
    ): Response<ResponseLogInDto>
}