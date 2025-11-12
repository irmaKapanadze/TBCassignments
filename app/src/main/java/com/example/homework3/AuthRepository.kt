package com.example.homework3

import com.example.homework3.authentication.AuthApi
import retrofit2.Response

class AuthRepository(private val api: AuthApi) {
    suspend fun login(email: String, password: String): Response<LoginResponse> {
        val request = LoginRequest(email, password)
        return api.login(request)
    }
    suspend fun register(email: String,password: String): Response<RegisterResponse> {
        val request = RegisterRequest(email,password)
        return api.register(request)
    }
}