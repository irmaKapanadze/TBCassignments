package com.example.homework3.presentation.authentication.register_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.HttpClient
import com.example.homework3.data.auth.models.RequestRegisterDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegistrationViewModel : ViewModel() {

    private val registrationService = HttpClient.registrationService
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    private val _isSuccess = MutableStateFlow(false)
    val isSuccess: StateFlow<Boolean> = _isSuccess.asStateFlow()
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun register(email: String, password: String) {
        if (_isLoading.value) return
        _errorMessage.value = null
        _isSuccess.value = false
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val registrationDto = RequestRegisterDto(email = email, password = password)
                val response = registrationService.register(registrationDto)
                if (response.isSuccessful) {
                    _isSuccess.value = true

                } else {
                    val errorBody = response.errorBody()?.string() ?: "Unknown server error"
                    _errorMessage.value = "registration failed: $errorBody"
                }
            } catch (e: Exception) {
                _errorMessage.value = "Network connection error: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}