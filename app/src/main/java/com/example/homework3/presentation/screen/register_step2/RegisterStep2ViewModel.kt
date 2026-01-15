package com.example.homework3.presentation.screen.register_step2

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.register_step2.RegisterStep2UseCase
import com.example.homework3.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterStep2ViewModel @Inject constructor(private val useCase: RegisterStep2UseCase) :
    BaseViewModel<RegisterStep2State, RegisterStep2Event, RegisterStep2SideEffect>(
        RegisterStep2State()
    ) {
    override fun onEvent(event: RegisterStep2Event) {
        when (event) {
            is RegisterStep2Event.OnBackButtonClick -> emitSideEffect(RegisterStep2SideEffect.NavigateBack)
            is RegisterStep2Event.OnUsernameChange -> updateState { copy(event.username) }
            is RegisterStep2Event.OnRegisterButtonClick -> registerUser(
                event.email,
                event.password,
                event.username
            )

            is RegisterStep2Event.OnAgeChange -> updateState { copy(age=event.age) }
            is RegisterStep2Event.OnHeightChange -> updateState { copy(height=event.height) }
            is RegisterStep2Event.OnWeightChange -> updateState { copy(weight=event.weight) }
            is RegisterStep2Event.OnSexChange -> updateState { copy(sex=event.sex) }
            is RegisterStep2Event.OnSleepTimeChange -> updateState { copy(sleepTime=event.sleepTime) }
            is RegisterStep2Event.OnWakeUpTimeChange -> updateState { copy(wakeUpTime=event.wakeUpTime) }
        }
    }

    private fun registerUser(email: String, password: String, username: String) {
        viewModelScope.launch {
            useCase(email, password, username).collect { resource ->

                when (resource) {

                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = resource.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(isLoading = false)
                        }
                        emitSideEffect(
                            RegisterStep2SideEffect.NavigateHome
                        )
                    }

                    is Resource.Error -> {
                        updateState {
                            copy(isLoading = false)
                        }
                        emitSideEffect(
                            RegisterStep2SideEffect.ShowError(
                                resource.errorMessage
                            )
                        )
                    }
                }
            }
        }
    }
}
