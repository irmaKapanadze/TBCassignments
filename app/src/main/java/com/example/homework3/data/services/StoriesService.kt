package com.example.homework3.data.services

import com.example.homework3.data.models.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoriesService {
    @GET("0f76d541-3832-4a3c-927a-0593e060d6da")
    suspend fun getStories(): Response<List<StoryDto>>
}