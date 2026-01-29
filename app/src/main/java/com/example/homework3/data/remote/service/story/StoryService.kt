package com.example.homework3.data.remote.service.story

import com.example.homework3.data.remote.model.story.StoryDto
import retrofit2.Response
import retrofit2.http.GET

interface StoryService {
    @GET("stories")
    suspend fun getStories(): Response<List<StoryDto>>
}