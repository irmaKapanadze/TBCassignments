package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.common.BaseViewModel

class HomeViewModel : BaseViewModel<Unit, HomeEvent, HomeSideEffect>(Unit) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnRegisterClick -> emitSideEffect(HomeSideEffect.NavigateToRegisterPage)
            is HomeEvent.OnLogInClick -> emitSideEffect(HomeSideEffect.NavigateToLogInPage)
        }
    }
}