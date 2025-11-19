package com.example.homework3.data.network

import com.example.homework3.data.auth.services.LogInService
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.catch
import android.util.Log.e
import com.example.homework3.data.auth.models.RequestLogInDto
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import com.example.homework3.data.auth.models.ResponseLogInDto

class AuthRepository(private val service: LogInService, private val authDataStore: AuthDataStore) {
    private val _sideEffect = MutableSharedFlow<LogInSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    suspend fun getEmail(): String? {
        return authDataStore.getEmail().firstOrNull()
    }

    suspend fun logout() {
        val rememberMe = authDataStore.readRememberMeState().firstOrNull() ?: false
        if (!rememberMe) {
            authDataStore.clearToken()
        }
    }
    suspend fun logIn(request: RequestLogInDto) {
        try {
            val response = service.login(request)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    authDataStore.saveToken(body.token)
                    _sideEffect.emit(LogInSideEffect.NavigateToHome)
                } else {
                    _sideEffect.emit(LogInSideEffect.ShowError("Response body is null"))
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Unknown server error"
                _sideEffect.emit(LogInSideEffect.ShowError(errorMsg))
            }
        } catch (e: Exception) {
            val errorMessage = e.message ?: "An unexpected error occurred"
            _sideEffect.emit(LogInSideEffect.ShowError(errorMessage))
        }
    }
}