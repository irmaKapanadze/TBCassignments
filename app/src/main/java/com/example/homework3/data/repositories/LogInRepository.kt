package com.example.homework3.data.repositories

import com.example.homework3.data.storage.AuthDataStore
import com.example.homework3.data.network.models.RequestLogInDto
import com.example.homework3.data.network.models.ResponseLogInDto
import com.example.homework3.data.network.services.LogInService
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LogInRepository @Inject constructor(
    private val authService: LogInService,
    private val authDataStore: AuthDataStore
) {
    private val handleResponse = HandleResponse()

    fun logIn(
        request: RequestLogInDto,
        rememberMe: Boolean
    ): Flow<Resource<ResponseLogInDto>> {
        return handleResponse.safeApiCall {
            authService.login(request)
        }.onEach { resource ->
            if (resource is Resource.Success && resource.data != null) {
                authDataStore.saveEmail(request.email)
                if (rememberMe) {
                    authDataStore.saveToken(resource.data.token)
                }
            }
        }
    }

    suspend fun getEmail(): String? {
        return authDataStore.getEmail().firstOrNull()
    }
}