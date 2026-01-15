package com.example.homework3.presentation.screen.home

import com.example.homework3.presentation.common.BaseViewModel

class HomeViewModel : BaseViewModel<Unit, HomeEvent, HomeSideEffect>(Unit) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnLogInClick -> emitSideEffect(HomeSideEffect.NavigateToLogInPage)
            is HomeEvent.OnRegisterClick -> emitSideEffect(HomeSideEffect.NavigateToRegisterPage)
        }
    }
}