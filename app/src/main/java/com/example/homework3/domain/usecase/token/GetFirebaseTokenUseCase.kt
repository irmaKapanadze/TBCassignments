package com.example.homework3.domain.usecase.token

import com.example.homework3.domain.repository.token.AuthRepository
import javax.inject.Inject

class GetFirebaseTokenUseCase @Inject constructor(
    private val repo: AuthRepository
) {
    suspend operator fun invoke(): String? = repo.getIdToken()
}
