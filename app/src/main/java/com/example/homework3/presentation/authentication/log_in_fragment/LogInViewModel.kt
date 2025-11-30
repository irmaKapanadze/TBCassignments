package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import androidx.lifecycle.viewModelScope
import com.example.homework3.di.datastore.AuthDataStore
import kotlinx.coroutines.launch
import com.example.homework3.di.datastore.AuthDataStoreKeys.USER_EMAIL_KEY
import com.example.homework3.di.datastore.AuthDataStoreKeys.USER_TOKEN_KEY
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.LogInUseCase
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class LogInViewModel @Inject constructor(
    private val logInUseCase: LogInUseCase,
    private val authDataStore: AuthDataStore
) : ViewModel() {

    private val _loginState = MutableStateFlow(LogInState())
    val loginState: StateFlow<LogInState> = _loginState
    private val _sideEffect = MutableSharedFlow<LogInSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.LogIn -> handleLogIn(event.email, event.password, event.rememberMe)
        }
    }
    private fun handleLogIn(email: String, password: String, rememberMe: Boolean) {
        viewModelScope.launch {
            logInUseCase(email, password).collect { resource ->
                when (resource) {
                    is Resource.Loader -> {
                        _loginState.value = _loginState.value.copy(isLoading = resource.isLoading)
                    }

                    is Resource.Success -> {
                        authDataStore.saveValue(USER_EMAIL_KEY, email)
                        if (rememberMe) {
                            resource.data?.token?.let { token ->
                                authDataStore.saveValue(USER_TOKEN_KEY, token)
                            }
                        }

                        _loginState.value = LogInState(
                            isLoading = false,
                            data = resource.data,
                            error = null
                        )

                        _sideEffect.emit(LogInSideEffect.NavigateToHome)
                    }

                    is Resource.Error -> {
                        _loginState.value = LogInState(
                            isLoading = false,
                            data = null,
                            error = resource.errorMessage
                        )

                        _sideEffect.emit(
                            LogInSideEffect.ShowError(resource.errorMessage ?: "Unknown error")
                        )
                    }
                }
            }
        }
    }
}
