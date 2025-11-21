package com.example.homework3.data.network.services

import retrofit2.http.GET
import com.example.homework3.data.network.models.ChatDto
import retrofit2.Response
interface UserService {
    @GET("v1/d7d9436b-21c5-43f7-82f9-2334163351cf")
    suspend fun getChats(): Response<List<ChatDto>>
}