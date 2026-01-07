package com.example.homework3.data.remote.service.login

import com.example.homework3.data.remote.model.login.LogInRequestDto
import com.example.homework3.data.remote.model.login.LogInResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LogInService {
    @Headers("x-api-key: reqres-free-v1")
    @POST("login")
    suspend fun logInUser(@Body requestDto: LogInRequestDto): Response<LogInResponseDto>
}