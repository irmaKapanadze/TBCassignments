package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.repository.login.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInUseCase @Inject constructor(
    private val repository: LogInRepository,
) {
    suspend operator fun invoke(email: String, password: String): Flow<Resource<Unit>> {
        return repository.logInUser(email, password)
    }
}