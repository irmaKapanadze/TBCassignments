package com.example.homework3.domain.repository.login

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.login.LogInRequest
import com.example.homework3.domain.model.login.LogInResponse
import kotlinx.coroutines.flow.Flow

interface LogInRepository {
    fun logInUser(request: LogInRequest): Flow<Resource<LogInResponse>>
}