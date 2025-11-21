package com.example.homework3.presentation.authentication.log_in_fragment

import androidx.lifecycle.ViewModel
import com.example.homework3.data.repositories.LogInRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.example.homework3.data.network.models.RequestLogInDto
import com.example.homework3.data.common.Resource

@HiltViewModel
class LogInViewModel @Inject constructor(private val authRepository: LogInRepository) :
    ViewModel() {
    private val _state = MutableStateFlow(LogInState())
    val state = _state.asStateFlow()
    private val _sideEffect = MutableSharedFlow<LogInSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()
    fun onEvent(event: LogInEvent) {
        when (event) {
            is LogInEvent.LogIn -> logIn(event.email, event.password, event.rememberMe)
        }
    }

    private fun logIn(email: String, password: String, rememberMe: Boolean) {
        viewModelScope.launch {
            val request = RequestLogInDto(email, password)
            authRepository.logIn(request, rememberMe).collect { resource ->
                when (resource) {
                    is Resource.Loader -> {
                        _state.value = _state.value.copy(isLoading = resource.isLoading)
                    }

                    is Resource.Success -> {
                        _sideEffect.emit(LogInSideEffect.NavigateToHome)
                    }

                    is Resource.Error -> {
                        _sideEffect.emit(LogInSideEffect.ShowError(resource.errorMessage))
                    }
                }
            }
        }
    }


}
