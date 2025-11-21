package com.example.homework3.presentation.authentication.register_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.network.models.RequestRegisterDto
import com.example.homework3.data.repositories.RegisterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import com.example.homework3.data.common.Resource

@HiltViewModel
class RegistrationViewModel @Inject constructor(private val registerRepository: RegisterRepository) :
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
            val request = RequestRegisterDto(email, password)
            registerRepository.register(request)
                .collect { resource ->
                    when (resource) {
                        is Resource.Loader -> {
                            _state.value = _state.value.copy(isLoading = resource.isLoading)
                        }

                        is Resource.Success -> {
                            _sideEffect.emit(
                                RegisterSideEffect.NavigateToLogIn(
                                    email = email,
                                    password = password
                                )
                            )
                        }

                        is Resource.Error -> {
                            _sideEffect.emit(RegisterSideEffect.ShowError(resource.errorMessage))
                        }
                    }
                }
        }
    }
}
