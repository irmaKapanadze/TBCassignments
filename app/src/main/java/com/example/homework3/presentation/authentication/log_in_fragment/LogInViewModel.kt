package com.example.homework3.presentation.authentication.log_in_fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.network.AuthRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class LogInViewModel(private val authRepository: AuthRepository) : ViewModel() {
    sealed class LoginResult {
        object Loading : LoginResult()
        data class Success(val token: String) : LoginResult()
        data class Error(val message: String) : LoginResult()
    }

    private val _loginEvent = MutableSharedFlow<LoginResult>()
    val loginEvent = _loginEvent.asSharedFlow()

    private val _navigateToHome = MutableSharedFlow<Unit>()
    val navigateToHome = _navigateToHome.asSharedFlow()

    fun login(email: String, password: String,rememberMe:Boolean) {
        authRepository.login(email, password,rememberMe)
            .onEach { result ->
                when (result) {
                    is AuthRepository.LoginResult.Loading -> {
                        _loginEvent.emit(LoginResult.Loading)
                    }
                    is AuthRepository.LoginResult.Success -> {
                        _loginEvent.emit(LoginResult.Success(result.token))
                        _navigateToHome.emit(Unit)
                    }
                    is AuthRepository.LoginResult.Error -> {
                        _loginEvent.emit(LoginResult.Error(result.message))
                    }
                }
            }.launchIn(viewModelScope)
    }
}
