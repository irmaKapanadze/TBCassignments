package com.example.homework3.presentation.authentication.profile_info_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.network.AuthRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class ProfileInfoViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _logoutEvent = MutableSharedFlow<Unit>()
    val logoutEvent = _logoutEvent.asSharedFlow()

    private val _emailFlow = MutableSharedFlow<String?>()
    val emailFlow = _emailFlow.asSharedFlow()

    fun loadEmail() {
        viewModelScope.launch {
            val email = authRepository.getEmail()
            _emailFlow.emit(email)
        }
    }

    fun onLogoutClicked() {
        viewModelScope.launch {
            authRepository.logout()
            _logoutEvent.emit(Unit)
        }
    }
}
