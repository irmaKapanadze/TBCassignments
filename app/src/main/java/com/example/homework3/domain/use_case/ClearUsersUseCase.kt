package com.example.homework3.domain.use_case

import com.example.homework3.domain.repository.UserRepository
import javax.inject.Inject

class ClearUsersUseCase @Inject constructor(
    private val repository: UserRepository,
) {
    suspend operator fun invoke() {
        repository.clearAllUsers()
    }
}