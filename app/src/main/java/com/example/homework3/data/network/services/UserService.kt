package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.ApiResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface UserService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): Response<ApiResponse>
}