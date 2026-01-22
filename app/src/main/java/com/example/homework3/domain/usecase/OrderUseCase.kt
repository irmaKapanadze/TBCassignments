package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.OrderResponse
import com.example.homework3.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderUseCase @Inject constructor(private val repository: OrderRepository) {
    operator fun invoke(): Flow<Resource<OrderResponse>> {
        return repository.getOrders()
    }
}