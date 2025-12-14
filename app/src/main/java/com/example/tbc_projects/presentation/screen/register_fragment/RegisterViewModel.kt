package com.example.tbc_projects.presentation.screen.register_fragment

import androidx.lifecycle.viewModelScope
import com.example.tbc_projects.domain.use_case.DeleteUserCompletelyUseCase
import com.example.tbc_projects.domain.use_case.RegisterUseCase
import com.example.tbc_projects.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val deleteUserCompletelyUseCase: DeleteUserCompletelyUseCase
) : BaseViewModel<RegisterState>(RegisterState()) {
    private var registerJob: Job? = null
    private val _sideEffect = Channel<RegisterSideEffect>(Channel.BUFFERED)
    val sideEffect = _sideEffect.receiveAsFlow()
    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.Submit -> handleSubmit(event)
            is RegisterEvent.OnBackClick -> handleBackClick()
            is RegisterEvent.OnSwitchClick -> handleSwitchClick()
        }
    }

    private fun handleSubmit(event: RegisterEvent.Submit) {
        registerJob=viewModelScope.launch {

            updateState {
                copy(isLoading = true, error = null)
            }

            val result = registerUseCase(
                name = event.name,
                email = event.email,
                gender = event.gender,
                password = event.password
            )

            result
                .onSuccess {
                    updateState { copy(isLoading = false) }
                    _sideEffect.send(RegisterSideEffect.NavigateNext)
                }
                .onFailure { throwable ->
                    updateState { copy(isLoading = false) }
                    _sideEffect.send(
                        RegisterSideEffect.ShowError(
                            throwable.message ?: "Unknown error"
                        )
                    )
                }
        }
    }
    private fun handleBackClick(){
        registerJob?.cancel()
        updateState { copy(isLoading = false) }
        viewModelScope.launch{
            deleteUserCompletelyUseCase()
            _sideEffect.send(RegisterSideEffect.NavigateBack)
        }
    }
    private fun handleSwitchClick(){
        registerJob?.cancel()
        updateState { copy(isLoading = false) }
        viewModelScope.launch {
            deleteUserCompletelyUseCase()
            _sideEffect.send(RegisterSideEffect.NavigateNext)
        }
    }
}