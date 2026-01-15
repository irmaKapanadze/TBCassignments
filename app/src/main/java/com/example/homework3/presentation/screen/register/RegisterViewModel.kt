package com.example.homework3.presentation.screen.register

import com.example.homework3.domain.common.ValidationResult
import com.example.homework3.domain.usecase.register.RegisterUseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val registerUseCase: RegisterUseCase) :
    BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(RegisterState()) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.OnBackButtonClick -> emitSideEffect(RegisterSideEffect.NavigateBack)
            is RegisterEvent.OnNextButtonClick -> validate(event.email, event.password)
            is RegisterEvent.OnEmailChange ->updateState { copy(email=event.email) }
            is RegisterEvent.OnPasswordChange -> updateState { copy(password = event.password) }
        }
    }

    private fun validate(email: String, password: String) {
        val result = registerUseCase(email, password)
        when (result) {
            is ValidationResult.Error -> emitSideEffect(RegisterSideEffect.ShowError(result.message))
            is ValidationResult.Success -> emitSideEffect(RegisterSideEffect.NavigateToStep2)
        }
    }
}


