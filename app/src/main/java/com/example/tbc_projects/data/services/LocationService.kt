package com.example.tbc_projects.data.services

import com.example.tbc_projects.data.models.LocationDto
import retrofit2.Response
import retrofit2.http.GET

interface LocationService {
    @GET("d7c6d734-6080-4045-a196-7da16339b6d7")
    suspend fun getLocations(): Response<List<LocationDto>>
}