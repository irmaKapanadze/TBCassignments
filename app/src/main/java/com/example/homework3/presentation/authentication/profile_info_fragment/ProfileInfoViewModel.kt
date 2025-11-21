package com.example.homework3.presentation.authentication.profile_info_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.repositories.ProfileInfoFragmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class ProfileInfoViewModel @Inject constructor(private val repository: ProfileInfoFragmentRepository) :
    ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()
    private val _uiEvent = MutableSharedFlow<ProfileNavigationEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        loadUserEmail()
    }

    fun onEvent(event: ProfileInfoEvent) {
        when (event) {
            is ProfileInfoEvent.OnLogoutClicked -> {
                logout()
            }
        }
    }

    private fun loadUserEmail() {
        viewModelScope.launch {
            val email = repository.getUserEmail()
            _uiState.value = _uiState.value.copy(userEmail = email)
        }
    }

    private fun logout() {
        viewModelScope.launch {
            repository.logout()
            _uiEvent.emit(ProfileNavigationEvent.NavigateToLogin)
        }
    }
}
