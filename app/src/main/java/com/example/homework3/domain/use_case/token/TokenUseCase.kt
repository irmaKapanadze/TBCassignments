package com.example.homework3.domain.use_case.token

import com.example.homework3.domain.repository.token.TokenRepository
import javax.inject.Inject

class TokenUseCase @Inject constructor(
    private val tokenRepository: TokenRepository
){
    suspend operator fun invoke(): String {
        return tokenRepository.fetchToken()
    }
}