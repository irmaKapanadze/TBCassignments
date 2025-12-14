package com.example.tbc_projects.domain.repository

interface RegisterRepository {
    suspend fun register(
        name: String,
        email: String,
        gender: String,
        password: String,
    ): Result<Unit>

    suspend fun rollbackRegistration(): Result<Unit>
}