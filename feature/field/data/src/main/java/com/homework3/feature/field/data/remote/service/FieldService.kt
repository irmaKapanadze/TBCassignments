package com.homework3.feature.field.data.remote.service

import com.homework3.feature.field.data.remote.model.FieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FieldService {
    @GET("fields")
    suspend fun getFields(): Response<List<List<FieldDto>>>
}