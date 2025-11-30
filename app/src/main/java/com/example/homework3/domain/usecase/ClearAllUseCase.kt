package com.example.homework3.domain.usecase

import com.example.homework3.domain.repository.AuthRepository
import javax.inject.Inject

class ClearAllUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend fun execute() {
        repository.clearAll()
    }
}