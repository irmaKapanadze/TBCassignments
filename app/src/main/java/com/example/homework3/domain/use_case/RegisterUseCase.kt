package com.example.homework3.domain.use_case

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow

class RegisterUseCase(private val repository: RegisterRepository) {
    operator fun invoke(email: String, password: String): Flow<Resource<RegisterResponse>> {
        return repository.registerUser(RegisterRequest(email, password))
    }
}