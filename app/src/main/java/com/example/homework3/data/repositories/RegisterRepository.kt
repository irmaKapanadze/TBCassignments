package com.example.homework3.data.repositories

import com.example.homework3.data.network.models.RequestRegisterDto
import com.example.homework3.data.network.models.ResponseRegisterDto
import com.example.homework3.data.network.services.RegisterService
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RegisterRepository @Inject constructor(
    private val registerService: RegisterService
) {
    private val handleResponse = HandleResponse()

    fun register(request: RequestRegisterDto): Flow<Resource<ResponseRegisterDto>> {
        return handleResponse.safeApiCall {
            registerService.register(request)
        }
    }
}
