package com.example.homework3.data.network.services

import retrofit2.http.GET
import com.example.homework3.data.network.models.LocationDto

interface ApiService {
    @GET("e3215354-6784-4bae-9bb9-25b39360971b")
    suspend fun getCards(): List<LocationDto>
}