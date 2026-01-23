package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.MessageResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface MessagesService {
    @GET("chats")
    suspend fun getMessages(): Response<MessageResponseDto>
}