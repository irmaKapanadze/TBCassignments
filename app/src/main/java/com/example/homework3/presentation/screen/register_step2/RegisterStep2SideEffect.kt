package com.example.homework3.presentation.screen.register_step2

sealed interface RegisterStep2SideEffect {
    data object NavigateBack: RegisterStep2SideEffect
    data object NavigateHome : RegisterStep2SideEffect
    data class ShowError(val error:String): RegisterStep2SideEffect
}
