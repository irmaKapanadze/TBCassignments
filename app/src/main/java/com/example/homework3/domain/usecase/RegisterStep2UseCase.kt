package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.common.ValidationResult
import com.example.homework3.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RegisterStep2UseCase @Inject constructor(
    private val repository: RegisterRepository,
) {
    suspend operator fun invoke(email: String, password: String,username:String): Flow<Resource<Unit>> {
        if (username.isBlank()) {
            return flow {
                emit(
                    Resource.Error(
                        errorMessage = "Username can't be empty"
                    )
                )
            }
        }
            return repository.registerUser(email, password)
    }
}