package com.example.homework3.data.repositories

import com.example.homework3.data.network.models.LogInRequestDto
import com.example.homework3.data.network.services.LogInService
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.mapper.toDomain
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.LogInResponse
import com.example.homework3.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LogInRepositoryImpl @Inject constructor(
    private val authService: LogInService,
    private val handleResponse: HandleResponse
): LogInRepository{
    override fun login(
        email: String,
        password: String
    ): Flow<Resource<LogInResponse>> {
        val body = LogInRequestDto(email, password)
        return handleResponse.safeApiCall {
            authService.login(body)
        }.map { resource ->
            when (resource) {
                is Resource.Success -> Resource.Success(resource.data.toDomain())
                is Resource.Error -> Resource.Error(resource.errorMessage)
                is Resource.Loader -> Resource.Loader(resource.isLoading)
            }
        }
    }
}