package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.models.User
import com.example.tbc_projects.domain.repository.LogInRepository
import com.example.tbc_projects.domain.validation.EmailValidator
import javax.inject.Inject

class LogInUseCase @Inject constructor(
    private val repository: LogInRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User>{
        if (!EmailValidator.isValid(email)) {
            return Result.failure(
                IllegalArgumentException()
            )
        }

        if (password.isBlank()) {
            return Result.failure(
                IllegalArgumentException()
            )
        }
        return repository.logInUser(
            email = email,
            password = password
        )
    }
}