package com.example.homework3.data.remote.service.category

import com.example.homework3.data.remote.model.category.CategoryResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface CategoryService {
    @GET("categories")
    suspend fun getCategories(): Response<CategoryResponseDto>
}