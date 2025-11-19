package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.network.AuthEvent
import com.example.homework3.data.network.AuthRepository
import kotlinx.coroutines.launch
import com.example.homework3.data.auth.models.RequestLogInDto

class LogInViewModel(private val authRepository: AuthRepository) : ViewModel() {

    val sideEffect = authRepository.sideEffect

    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.LogIn -> {
                viewModelScope.launch {
                    val request = RequestLogInDto(event.email, event.password)
                    authRepository.logIn(request)
                }
            }
        }
    }
}
