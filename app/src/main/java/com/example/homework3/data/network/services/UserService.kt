package com.example.homework3.data.network.services

import com.example.homework3.data.network.models.UserDto
import retrofit2.Response
import retrofit2.http.GET

interface UserService {
    @GET("3668d139-e182-4fe2-b909-6259524117cb")
    suspend fun getUsers(): Response<List<UserDto>>
}