package com.example.homework3.domain.repository.token

interface TokenRepository {
    suspend fun fetchToken():String
}