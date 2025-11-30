package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val registerRepository: RegisterRepository
) {
    operator fun invoke(email: String, password: String): Flow<Resource<RegisterResponse>> {
        return registerRepository.register(
            email = email, password = password
        )
    }
}