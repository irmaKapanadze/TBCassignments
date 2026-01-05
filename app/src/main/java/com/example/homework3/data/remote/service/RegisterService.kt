package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.RegisterRequestDto
import com.example.homework3.data.remote.model.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET

interface RegisterService {
    @GET("register")
    suspend fun registerUser(@Body request: RegisterRequestDto): Response<RegisterResponseDto>
}