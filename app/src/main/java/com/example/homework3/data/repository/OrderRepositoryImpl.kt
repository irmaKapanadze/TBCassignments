package com.example.homework3.data.repository

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.toDomain
import com.example.homework3.data.remote.service.OrdersService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.OrderResponse
import com.example.homework3.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val orderService: OrdersService

    ) : OrderRepository {
    override fun getOrders(): Flow<Resource<OrderResponse>> {
        return handleResponse.safeApiCall {
            orderService.getClothes()
        }.asResource {
            it.toDomain()
        }
    }
}