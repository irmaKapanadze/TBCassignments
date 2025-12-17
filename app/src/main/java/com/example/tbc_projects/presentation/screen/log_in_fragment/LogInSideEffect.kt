package com.example.tbc_projects.presentation.screen.log_in_fragment

sealed class LogInSideEffect {
    data object NavigateNext : LogInSideEffect()
    data object NavigateToRegister : LogInSideEffect()
    data class ShowError(val message: String) : LogInSideEffect()
    data object NavigateBack : LogInSideEffect()
}
