package com.example.homework3.data.repository

import android.util.Log
import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.toDomain
import com.example.homework3.data.remote.service.RegisterService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.data.remote.mapper.toDto

class RegisterRepositoryImpl @Inject constructor(
    val service: RegisterService,
    val handleResponse: HandleResponse,
) : RegisterRepository {
    override fun registerUser(request: RegisterRequest): Flow<Resource<RegisterResponse>>{
        Log.d("RegisterRepository", "request=$request")
        return handleResponse.safeApiCall {
            service.registerUser(request.toDto())
        }.asResource {dto->
            Log.d("RegisterRepository", "response dto=$dto")
            dto.toDomain()
        }
    }
}