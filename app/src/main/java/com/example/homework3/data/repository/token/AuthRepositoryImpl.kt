package com.example.homework3.data.repository.token

import com.example.homework3.domain.repository.token.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun getIdToken(): String? {
        return firebaseAuth.currentUser
            ?.getIdToken(true)
            ?.await()
            ?.token
    }
}
