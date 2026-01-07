package com.example.homework3.data.repository.login

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.login.toDomain
import com.example.homework3.data.remote.mapper.login.toDto
import com.example.homework3.data.remote.service.login.LogInService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.login.LogInRequest
import com.example.homework3.domain.model.login.LogInResponse
import com.example.homework3.domain.repository.login.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInRepositoryImpl @Inject constructor(
    private val service: LogInService,
    private val handleResponse: HandleResponse,
) : LogInRepository {
    override fun logInUser(request: LogInRequest): Flow<Resource<LogInResponse>> {
        return handleResponse.safeApiCall {
            service.logInUser(request.toDto())
        }.asResource {
            it.toDomain()
        }
    }
}