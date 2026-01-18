package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.menu.MenuEvent
import com.example.homework3.presentation.screen.menu.MenuSideEffect

class MenuViewModel : BaseViewModel<Unit, MenuEvent, MenuSideEffect>(Unit) {
    override fun onEvent(event: MenuEvent) {
        when (event) {
            is MenuEvent.OnRegisterClick -> emitSideEffect(MenuSideEffect.NavigateToRegisterPage)
            is MenuEvent.OnLogInClick -> emitSideEffect(MenuSideEffect.NavigateToLogInPage)
        }
    }
}