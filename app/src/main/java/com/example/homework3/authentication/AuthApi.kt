package com.example.homework3.authentication

import com.example.homework3.LoginRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import com.example.homework3.LoginResponse
import com.example.homework3.RegisterRequest
import com.example.homework3.RegisterResponse
import retrofit2.http.Headers

interface AuthApi {
    @Headers("x-api-key: reqres-free-v1")
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @Headers("x-api-key: reqres-free-v1")
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>
}