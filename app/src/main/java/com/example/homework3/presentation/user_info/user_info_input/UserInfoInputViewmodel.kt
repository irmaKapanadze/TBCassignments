package com.example.homework3.presentation.user_info.user_info_input

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import com.example.homework3.data.repositories.UserInfoRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


@HiltViewModel
class UserInfoInputViewmodel @Inject constructor(private val userInfoRepository: UserInfoRepository) :
    ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<UiSideEffects>()
    val sideEffect = _sideEffect.asSharedFlow()

    fun onEvent(event: UiEvent) {
        when (event) {
            is UiEvent.SaveButtonClicked -> {
                saveUserInfo(
                    name = event.name,
                    lastName = event.lastName,
                    email = event.email
                )
            }

            UiEvent.ReadDataButtonClicked -> {
                navigateToDisplayScreen()
            }
        }
    }

    private fun saveUserInfo(name: String, lastName: String, email: String) {
        if (name.isBlank() || lastName.isBlank() || email.isBlank()) {
            sendSideEffect(UiSideEffects.ShowSnackBar("გთხოვთ, შეავსოთ ყველა ველი"))
            return
        }
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                userInfoRepository.updateUserInfo(
                    name = name,
                    lastName = lastName,
                    email = email
                )
                sendSideEffect(UiSideEffects.ShowSnackBar("მონაცემები წარმატებით შეინახა"))
            } catch (e: Exception) {
                sendSideEffect(UiSideEffects.ShowSnackBar("შენახვისას მოხდა შეცდომა"))
            } finally {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }
        }
    }

    private fun navigateToDisplayScreen() {
        sendSideEffect(UiSideEffects.NavigateToDisplayScreen)
    }

    private fun sendSideEffect(effect: UiSideEffects) {
        viewModelScope.launch {
            _sideEffect.emit(effect)
        }
    }
}
