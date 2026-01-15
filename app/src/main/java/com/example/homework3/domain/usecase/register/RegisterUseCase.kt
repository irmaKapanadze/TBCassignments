package com.example.homework3.domain.usecase.register

import com.example.homework3.domain.common.ValidationResult
import javax.inject.Inject

class RegisterUseCase @Inject constructor() {
    operator fun invoke(
        email: String,
        password: String
    ): ValidationResult {

        if (email.isBlank() || password.isBlank()) {
            return ValidationResult.Error(
                "Fields must not be empty"
            )
        }

        val emailRegex =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()

        if (!email.matches(emailRegex)) {
            return ValidationResult.Error(
                "Invalid email format"
            )
        }

        if (password.length < 6) {
            return ValidationResult.Error(
                "Password must be at least 6 characters"
            )
        }

        return ValidationResult.Success
    }
}