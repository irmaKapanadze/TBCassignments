package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.RequestRegisterDto
import com.example.homework3.data.network.models.ResponseRegisterDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface RegisterService {
    @POST(value = "register")
    suspend fun register(
        @Body request: RequestRegisterDto
    ): Response<ResponseRegisterDto>
}