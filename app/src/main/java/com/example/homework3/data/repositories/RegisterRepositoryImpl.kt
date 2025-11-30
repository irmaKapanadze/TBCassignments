package com.example.homework3.data.repositories

import com.example.homework3.data.network.services.RegisterService
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.mapper.toDomain
import com.example.homework3.data.network.models.RegisterRequestDto
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RegisterRepositoryImpl @Inject constructor(
    private val registerService: RegisterService,
    private val handleResponse: HandleResponse
) : RegisterRepository {
    override fun register(email: String, password: String): Flow<Resource<RegisterResponse>> {
        val body = RegisterRequestDto(email, password)
        return handleResponse.safeApiCall {
            registerService.register(body)
        }.map { resource ->
            when (resource) {
                is Resource.Success -> Resource.Success(resource.data.toDomain())
                is Resource.Error -> Resource.Error(resource.errorMessage)
                is Resource.Loader -> Resource.Loader(resource.isLoading)
            }
        }
    }
}