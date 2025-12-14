package com.example.tbc_projects.presentation.screen.home_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val _sideEffect = Channel<HomeSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()
    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.ClickOnLogIn -> navigate(HomeSideEffect.NavigateToLogIn)
            is HomeEvent.ClickOnRegister -> navigate(HomeSideEffect.NavigateToRegister)
        }
    }
    private fun navigate(effect: HomeSideEffect) {
        viewModelScope.launch {
            _sideEffect.send(effect)
        }
    }
}