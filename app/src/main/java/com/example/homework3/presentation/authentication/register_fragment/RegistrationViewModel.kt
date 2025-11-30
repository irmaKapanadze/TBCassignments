package com.example.homework3.presentation.authentication.register_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.mapper.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.update

@HiltViewModel
class RegistrationViewModel @Inject constructor(private val registerUseCase: RegisterUseCase) :
    ViewModel() {
    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()
    private val _sideEffect = MutableSharedFlow<RegisterSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()
    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.Register -> register(event.email, event.password)
        }
    }

    private fun register(email: String, password: String) {
            viewModelScope.launch {
                registerUseCase(email, password).collect { resource ->
                    when (resource) {
                        is Resource.Loader -> {
                            _state.update { it.copy(loading = resource.isLoading) }
                        }
                        is Resource.Success -> {
                            _state.update {
                                it.copy(
                                    loading = false,
                                    success = resource.data.toUiModel(),
                                    error = null
                                )
                            }
                            _sideEffect.emit(RegisterSideEffect.NavigateToLogIn(email,password))
                        }

                        is Resource.Error -> {
                            _state.update {
                                it.copy(
                                    loading = false,
                                    error = resource.errorMessage,
                                    success = null
                                )
                            }
                            _sideEffect.emit(RegisterSideEffect.ShowError(resource.errorMessage))
                        }
                    }
                }
            }
        }
    }
