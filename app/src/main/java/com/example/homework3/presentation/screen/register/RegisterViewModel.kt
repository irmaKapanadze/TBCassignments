package com.example.homework3.presentation.screen.register

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.use_case.register.RegisterUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.register.mapper.toDomain
import com.example.homework3.presentation.screen.register.model.RegisterRequestUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    val registerUseCase: RegisterUseCase,
) : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(RegisterState()) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.OnRegisterClicked -> registerUser(
                event.requestUi
            )

            is RegisterEvent.OnBackClicked -> emitSideEffect(RegisterSideEffect.NavigateBack)
        }
    }

    private fun registerUser(
        requestUi: RegisterRequestUi
    ) {
        viewModelScope.launch {
            registerUseCase(requestUi.toDomain()).collect { resource ->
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