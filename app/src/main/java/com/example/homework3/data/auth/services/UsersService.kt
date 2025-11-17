package com.example.homework3.data.auth.services

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Response
import com.example.homework3.data.auth.models.UserResponse

interface UsersService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int = 1
    ): Response<UserResponse>
}