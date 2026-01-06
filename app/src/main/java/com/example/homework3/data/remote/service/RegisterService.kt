package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.RegisterRequestDto
import com.example.homework3.data.remote.model.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface RegisterService {
    @Headers("x-api-key: reqres-free-v1")
    @POST("register")
    suspend fun registerUser(@Body request: RegisterRequestDto): Response<RegisterResponseDto>
}