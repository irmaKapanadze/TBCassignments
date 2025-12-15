package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.AuthRepository
import javax.inject.Inject

class CheckUserSessionUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(): Boolean {
        return authRepository.isUserLoggedIn()
    }
}