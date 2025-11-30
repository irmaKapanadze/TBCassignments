package com.example.homework3.presentation.authentication.profile_info_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.di.datastore.AuthDataStore
import com.example.homework3.di.datastore.AuthDataStoreKeys.USER_EMAIL_KEY
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first

@HiltViewModel
class ProfileInfoViewModel @Inject constructor(private val authDataStore: AuthDataStore) :
    ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState = _uiState.asStateFlow()
    private val _uiEvent = MutableSharedFlow<ProfileSideEffect>()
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
            val email = authDataStore.readValue(USER_EMAIL_KEY).first()
            _uiState.value = _uiState.value.copy(userEmail = email)
        }
    }

    private fun logout() {
        viewModelScope.launch {
            authDataStore.clearAll()
            _uiEvent.emit(ProfileSideEffect.NavigateToLogin)
        }
    }
}
