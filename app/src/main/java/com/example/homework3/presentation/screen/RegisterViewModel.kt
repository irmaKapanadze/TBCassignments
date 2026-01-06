package com.example.homework3.presentation.screen

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.use_case.RegisterUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import android.util.Log

@HiltViewModel
class RegisterViewModel @Inject constructor(
    val registerUseCase: RegisterUseCase,
) : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(RegisterState()) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.OnRegisterClicked -> registerUser(
                event.email,
                event.username,
                event.password1,
                event.password2
            )

            is RegisterEvent.OnBackClicked -> emitSideEffect(RegisterSideEffect.NavigateBack)
        }
    }

    private fun registerUser(
        email: String,
        username: String,
        password1: String,
        password2: String,
    ) {
        viewModelScope.launch {
            Log.d("RegisterViewModel", "calling useCase")
            registerUseCase(email, username, password1, password2).collect { resource ->
                when (resource) {
                            is Resource.Loader -> {
                        updateState {
                            copy(isLoading = resource.isLoading)
                        }
                    }
                    is Resource.Success -> emitSideEffect(RegisterSideEffect.NavigateToLogIn)
                    is Resource.Error -> emitSideEffect(RegisterSideEffect.ShowError(resource.errorMessage))
                }
            }
        }
    }
}