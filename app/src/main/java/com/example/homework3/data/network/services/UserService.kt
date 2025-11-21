package com.example.homework3.data.network.services

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.homework3.data.network.models.UsersListResponseDto

interface UserService {
    @GET("users")
    suspend fun getUsers(
        @Query("page") page: Int
    ): Response<UsersListResponseDto>
}