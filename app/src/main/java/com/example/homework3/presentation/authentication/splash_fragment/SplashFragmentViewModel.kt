package com.example.homework3.presentation.authentication.splash_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class SplashFragmentViewModel : ViewModel() {
    private val _sideEffect = MutableSharedFlow<SplashSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()
    fun onEvent(event: SplashEvent) {
        when (event) {
            is SplashEvent.CheckAuthentication -> {
                observeSideEffects(event.repository)
            }
        }
    }

    private fun observeSideEffects(repository: SplashFragmentRepository) {
        viewModelScope.launch {
            launch {
                repository.navigationEffect.collect { effectFromRepo ->
                    _sideEffect.emit(effectFromRepo)
                }
            }
            repository.checkUserAndEmitEffect()
        }
    }
}