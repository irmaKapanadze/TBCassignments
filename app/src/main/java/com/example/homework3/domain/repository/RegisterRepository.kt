package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.domain.model.RegisterResponse
import kotlinx.coroutines.flow.Flow

interface RegisterRepository {
    fun registerUser(request: RegisterRequest): Flow<Resource<RegisterResponse>>
}