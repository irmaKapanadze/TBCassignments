package com.example.homework3.presentation.authentication.home_page_fragment

import com.example.homework3.data.HttpClient
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.auth.storage.AuthDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeFragmentViewModel:ViewModel(){
    private val authDataStore = AuthDataStore
    private val _isLoggedOut = MutableStateFlow(false)
    val isLoggedOut: StateFlow<Boolean> = _isLoggedOut.asStateFlow()
    fun logout() {
        viewModelScope.launch {
            authDataStore.clearToken()
            _isLoggedOut.value = true
        }
    }
}