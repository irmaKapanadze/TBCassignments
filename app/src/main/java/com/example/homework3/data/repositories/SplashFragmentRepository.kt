package com.example.homework3.data.repositories

import com.example.homework3.data.storage.AuthDataStore
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SplashFragmentRepository @Inject constructor(private val authDataStore: AuthDataStore) {
    suspend fun isUserLoggedIn(): Boolean {
        val token = authDataStore.readToken().first()
        return !token.isNullOrBlank()
    }
}