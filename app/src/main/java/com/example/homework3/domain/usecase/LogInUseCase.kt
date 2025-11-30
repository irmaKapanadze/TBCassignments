package com.example.homework3.domain.usecase

import com.example.homework3.data.datastore.AuthDataStore
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.LogInResponse
import com.example.homework3.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LogInUseCase @Inject constructor(private val logInRepository: LogInRepository,private val authDataStore: AuthDataStore){
    operator fun invoke(email: String, password: String): Flow<Resource<LogInResponse>> {
        return logInRepository.login(
            email = email, password = password
        )
    }
}