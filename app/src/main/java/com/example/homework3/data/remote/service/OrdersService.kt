package com.example.homework3.data.remote.service

import com.example.homework3.data.remote.model.OrderResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface OrdersService {
    @GET("orders")
    suspend fun getClothes(): Response<OrderResponseDto>
}