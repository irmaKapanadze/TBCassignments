package com.example.homework3.domain.repository.token

interface AuthRepository {
    suspend fun getIdToken(): String?
}
