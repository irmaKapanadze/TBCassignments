package com.example.homework3.domain.repository

import kotlinx.coroutines.flow.Flow
interface AuthRepository {
    suspend fun <T> saveValue(key: String, value: T, type: Class<T>)
    fun <T> readValue(key: String, type: Class<T>): Flow<T?>
    suspend fun clearAll()
}