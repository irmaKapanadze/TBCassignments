package com.example.homework3.domain.use_case.login

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.login.LogInRequest
import com.example.homework3.domain.model.login.LogInResponse
import com.example.homework3.domain.repository.login.LogInRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class LogInUseCase @Inject constructor(private val repository: LogInRepository) {
    operator fun invoke(
        request: LogInRequest,
    ): Flow<Resource<LogInResponse>> {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
        val email = request.email
        val password = request.password
        if (!email.matches(emailRegex) || email != "eve.holt@reqres.in") {
            return flowOf(Resource.Error("Email not valid!"))
        }
        return (
                repository.logInUser(
                    LogInRequest(email, password)
                )
                )
    }
}