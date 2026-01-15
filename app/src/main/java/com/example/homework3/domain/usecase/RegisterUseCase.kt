package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: RegisterRepository,
) {
    suspend operator fun invoke(email: String, password: String): Flow<Resource<Unit>> {
        return repository.registerUser(email, password)
    }
}