package com.example.homework3.domain.usecase

import com.example.homework3.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReadValueUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    fun <T> execute(key: String, type: Class<T>): Flow<T?> {
        return repository.readValue(key, type)
    }
}