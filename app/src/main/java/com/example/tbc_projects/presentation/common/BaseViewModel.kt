package com.example.tbc_projects.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S, E, SE>(
    initialState: S,
) : ViewModel() {

    protected val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state

    protected fun updateState(reducer: S.() -> S) {
        _state.update { it.reducer() }
    }

    private val _sideEffect = Channel<SE>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()

    protected fun sendSideEffect(effect: SE) {
        viewModelScope.launch {
            _sideEffect.send(effect)
        }
    }
}