package com.example.homework3.domain.repository.register

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.register.RegisterRequest
import com.example.homework3.domain.model.register.RegisterResponse
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    fun registerUser(request: RegisterRequest): Flow<Resource<RegisterResponse>>
}