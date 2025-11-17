package com.example.homework3.presentation.authentication.register_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.network.RegisterRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class RegistrationViewModel(private val registerRepository: RegisterRepository) : ViewModel() {
    sealed class RegisterResultState {
        object Loading : RegisterResultState()
        data class Success(val email: String) : RegisterResultState()
        data class Error(val message: String) : RegisterResultState()
    }

    private val _registerEvent = MutableSharedFlow<RegisterResultState>()
    val registerEvent = _registerEvent.asSharedFlow()

    private val _navigateToLogin = MutableSharedFlow<Unit>()
    val navigateToLogin = _navigateToLogin.asSharedFlow()

    fun register(email: String, password: String, repeatPassword: String) {
        if (password != repeatPassword) {
            viewModelScope.launch {
                _registerEvent.emit(RegisterResultState.Error("Passwords do not match"))
            }
            return
        }
        viewModelScope.launch {
            registerRepository.register(email, password)
                .collect { result ->
                    when (result) {
                        is RegisterRepository.RegisterResult.Loading -> {
                            _registerEvent.emit(RegisterResultState.Loading)
                        }
                        is RegisterRepository.RegisterResult.Success -> {
                            _registerEvent.emit(RegisterResultState.Success(result.email))
                            _navigateToLogin.emit(Unit)
                        }
                        is RegisterRepository.RegisterResult.Error -> {
                            _registerEvent.emit(RegisterResultState.Error(result.message))
                        }
                    }
                }
        }
    }
}
