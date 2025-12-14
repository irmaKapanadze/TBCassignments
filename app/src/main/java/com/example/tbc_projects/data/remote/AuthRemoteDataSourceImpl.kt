package com.example.tbc_projects.data.remote

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
) : AuthRemoteDataSource {
    override suspend fun registerUser(
        email: String,
        password: String,
    ): String {
        val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
        val uid = result.user?.uid
        if (uid.isNullOrBlank()) {
            throw IllegalStateException()
        }
        return uid
    }

    override suspend fun logInUser(email: String, password: String): String {
        val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
        val uid = result.user?.uid
        if (uid.isNullOrBlank()) {
            throw IllegalStateException()
        }
        return uid
    }

    override suspend fun deleteCurrentUser() {
        firebaseAuth.currentUser?.delete()?.await()
    }

    override fun getCurrentUserUid(): String?=firebaseAuth.currentUser?.uid
}
