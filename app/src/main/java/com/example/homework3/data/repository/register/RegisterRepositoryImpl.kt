package com.example.homework3.data.repository.register

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.register.toDomain
import com.example.homework3.data.remote.mapper.register.toDto
import com.example.homework3.data.remote.service.register.RegisterService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.register.RegisterRequest
import com.example.homework3.domain.model.register.RegisterResponse
import com.example.homework3.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    val service: RegisterService,
    val handleResponse: HandleResponse,
) : RegisterRepository {
    override fun registerUser(request: RegisterRequest): Flow<Resource<RegisterResponse>> {
        return handleResponse.safeApiCall {
            service.registerUser(request.toDto())
        }.asResource {
            it.toDomain()
        }
    }
}