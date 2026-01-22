package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.OrderResponse
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getOrders(): Flow<Resource<OrderResponse>>
}