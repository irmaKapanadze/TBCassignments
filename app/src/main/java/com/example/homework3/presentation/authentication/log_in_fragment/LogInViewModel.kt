package com.example.homework3.presentation.authentication.log_in_fragment

import com.example.homework3.data.HttpClient
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.homework3.data.auth.models.RequestLogInDto
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

class LogInViewModel:ViewModel(){
    private val authService = HttpClient.authService
    private val authDataStore = AuthDataStore
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isSuccess = MutableStateFlow(false)
    val isSuccess: StateFlow<Boolean> = _isSuccess.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isLoggedOut = MutableStateFlow(false)
    val isLoggedOut: StateFlow<Boolean> = _isLoggedOut.asStateFlow()


    fun login(email: String, password: String) {
        if (_isLoading.value) return
        _errorMessage.value = null
        _isSuccess.value = false
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val logInDto = RequestLogInDto(email = email, password = password)
                val response = authService.login(logInDto)

                if (response.isSuccessful) {
                    val token = response.body()?.token
                    if (token != null) {
                        authDataStore.saveToken(token)

                        _isSuccess.value = true
                    } else {
                        _errorMessage.value = "Authentication failed. Token is null."
                    }
                } else {
                    val errorBody = response.errorBody()?.string() ?: "Unknown error"
                    _errorMessage.value = "Authentication failed: $errorBody"
                }
            } catch (e: Exception) {
                _errorMessage.value = "${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun logout() {
        viewModelScope.launch {
            authDataStore.clearToken()
            _isLoggedOut.value = true
        }
    }
}