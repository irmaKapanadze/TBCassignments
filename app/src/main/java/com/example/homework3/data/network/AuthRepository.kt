package com.example.homework3.data.network

import com.example.homework3.data.auth.services.LogInService
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.catch
import android.util.Log.e
class AuthRepository(private val service: LogInService, private val authDataStore: AuthDataStore) {
    sealed class LoginResult {
        object Loading : LoginResult()
        data class Success(val token: String) : LoginResult()
        data class Error(val message: String) : LoginResult()
    }
    suspend fun getEmail(): String? {
        return authDataStore.getEmail().firstOrNull()
    }
    suspend fun logout() {
        val rememberMe = authDataStore.readRememberMeState().firstOrNull() ?: false
        if (!rememberMe) {
            authDataStore.clearToken()
        }
    }

    fun login(email: String, password: String,rememberMe:Boolean): Flow<LoginResult> = flow {
        emit(LoginResult.Loading)
            val savedEmail = authDataStore.getEmail().firstOrNull()
            val savedPassword = authDataStore.getPassword().firstOrNull()
            if (savedEmail == null || savedPassword == null) {
                emit(LoginResult.Error("User not registered"))
                return@flow
            }
            if (email == savedEmail && password == savedPassword) {

                val temporaryToken = "local_user_token_${System.currentTimeMillis()}"
                authDataStore.saveToken(temporaryToken)
                authDataStore.saveRememberMeState(rememberMe)
                emit(LoginResult.Success(temporaryToken))
            } else {
                emit(LoginResult.Error("Invalid credentials"))
            }
        }.catch { e ->
            emit(LoginResult.Error(e.localizedMessage ?: "Unexpected error"))
    }
}