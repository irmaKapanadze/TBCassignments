package com.example.homework3.data.repositories

import com.example.homework3.data.storage.AuthDataStore
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class ProfileInfoFragmentRepository @Inject constructor(
    private val authDataStore: AuthDataStore
) {
    suspend fun getUserEmail(): String? {
        return authDataStore.getEmail().first()
    }

    suspend fun logout() {
        authDataStore.clearAll()
    }
}