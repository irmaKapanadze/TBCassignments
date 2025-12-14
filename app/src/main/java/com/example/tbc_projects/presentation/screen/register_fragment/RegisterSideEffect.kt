package com.example.tbc_projects.presentation.screen.register_fragment

sealed class RegisterSideEffect {
    data object NavigateNext : RegisterSideEffect()
    data class ShowError(val message: String) : RegisterSideEffect()
    data object NavigateBack : RegisterSideEffect()
}