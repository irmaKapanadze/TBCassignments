package com.example.homework3.domain.use_case.register

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.register.RegisterRequest
import com.example.homework3.domain.model.register.RegisterResponse
import com.example.homework3.domain.repository.register.RegisterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RegisterUseCase @Inject constructor(private val repository: RegisterRepository) {
    operator fun invoke(
        request: RegisterRequest,
    ): Flow<Resource<RegisterResponse>> {
        val email = request.email
        val username = request.username
        val password1 = request.password
        val password2 = request.password2
        if (email.isBlank() || username!!.isBlank() || password1.isBlank() || password2!!.isBlank()) {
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