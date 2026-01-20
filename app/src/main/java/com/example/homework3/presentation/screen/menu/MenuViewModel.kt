package com.example.homework3.presentation.screen.menu

import com.example.homework3.presentation.common.BaseViewModel

class MenuViewModel : BaseViewModel<Unit, MenuEvent, MenuSideEffect>(Unit) {
    override fun onEvent(event: MenuEvent) {
        when (event) {
            is MenuEvent.OnRegisterClick -> emitSideEffect(MenuSideEffect.NavigateToRegisterPage)
            is MenuEvent.OnLogInClick -> emitSideEffect(MenuSideEffect.NavigateToLogInPage)
        }
    }
}
