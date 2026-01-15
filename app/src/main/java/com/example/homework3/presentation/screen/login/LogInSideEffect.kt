package com.example.homework3.presentation.screen.login

import com.example.homework3.presentation.screen.register_step2.RegisterStep2SideEffect

sealed interface LogInSideEffect {
    data object NavigateBack: LogInSideEffect
    data object NavigateHome : LogInSideEffect
    data class ShowError(val error:String): LogInSideEffect
}