package com.example.homework3.data.remote.service.post

import com.example.homework3.data.remote.model.post.PostDto
import retrofit2.Response
import retrofit2.http.GET

interface PostService {
    @GET("posts")
    suspend fun getPosts(): Response<List<PostDto>>
}