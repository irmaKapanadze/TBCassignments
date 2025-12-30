package com.example.tbc_projects.data.remote.service

import com.example.tbc_projects.data.remote.model.CategoryDto
import retrofit2.Response
import retrofit2.http.GET

interface CategoryService {
    @GET("0c08be03-49c2-493b-951c-6ba8a397dc72")
    suspend fun getCategories(): Response<List<CategoryDto>>
}