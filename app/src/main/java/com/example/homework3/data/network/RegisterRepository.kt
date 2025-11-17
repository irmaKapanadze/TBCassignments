package com.example.homework3.data.network

import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow

class RegisterRepository(private val authDataStore: AuthDataStore) {

    sealed class RegisterResult {
        object Loading : RegisterResult()
        data class Success(val email: String, val password: String) : RegisterResult()
        data class Error(val message: String) : RegisterResult()
    }

    fun register(email: String, password: String): Flow<RegisterResult> = flow {
        emit(RegisterResult.Loading)

        try {
            authDataStore.saveEmail(email)
            authDataStore.savePassword(password)
            emit(RegisterResult.Success(email, password))

        } catch (e: Exception) {
            emit(RegisterResult.Error(e.localizedMessage ?: "Unexpected error"))
        }
    }
}