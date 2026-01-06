package com.example.homework3.domain.use_case

import android.util.Log
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.RegisterRequest
import com.example.homework3.domain.model.RegisterResponse
import com.example.homework3.domain.repository.RegisterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RegisterUseCase @Inject constructor(private val repository: RegisterRepository) {
    operator fun invoke(
        email: String,
        username: String,
        password1: String,
        password2: String,
    ): Flow<Resource<RegisterResponse>> {
        if (email.isBlank() || username.isBlank() || password1.isBlank() || password2.isBlank()) {
            return flowOf(Resource.Error("Fill the fields!"))
        }
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
        if (!email.matches(emailRegex) || email != "eve.holt@reqres.in") {
            return flowOf(Resource.Error("Email not valid!"))
        }
        if (password1 != password2) {
            return flowOf(Resource.Error("Passwords don't match!"))
        }
        return (
                repository.registerUser(
                    RegisterRequest(email, password1)

                )
        )
    }
}