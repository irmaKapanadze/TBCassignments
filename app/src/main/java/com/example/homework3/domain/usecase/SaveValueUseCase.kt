package com.example.homework3.domain.usecase

import com.example.homework3.domain.repository.AuthRepository
import javax.inject.Inject

class SaveValueUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend fun <T> execute(key: String, value: T, type: Class<T>) {
        repository.saveValue(key, value, type)
    }
}