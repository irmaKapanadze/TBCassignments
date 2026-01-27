package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.TourDto
import retrofit2.Response
import retrofit2.http.GET

interface ToursService {
    @GET("tours")
    suspend fun getTours(): Response<List<TourDto>>
}