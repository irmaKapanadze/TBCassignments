package com.example.homework3.data.services

import com.example.homework3.data.models.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostsService {
    @GET("1e3f40b1-19a5-4986-ad60-fdc80c27234b")
    suspend fun getPosts(): Response<List<PostDto>>
}