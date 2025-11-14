package com.example.homework3.data.auth.services

import com.example.homework3.data.auth.models.RequestRegisterDto
import com.example.homework3.data.auth.models.ResponseRegisterDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface RegisterService {
    @Headers("x-api-key: reqres-free-v1")
    @POST(value="register")
    suspend fun register(
        @Body request: RequestRegisterDto
    ): Response<ResponseRegisterDto>
}