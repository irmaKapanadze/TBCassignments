package com.example.homework3.data.repository.token

import com.example.homework3.domain.repository.token.TokenRepository
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TokenRepositoryImpl @Inject constructor(
    private val firebaseMessaging: FirebaseMessaging
) : TokenRepository {
    override suspend fun fetchToken(): String {
        return firebaseMessaging.token.await()
    }
}