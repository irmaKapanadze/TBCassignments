package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.FieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FieldService {
    @GET("fields")
    suspend fun getFields(): Response<List<List<FieldDto>>>
}