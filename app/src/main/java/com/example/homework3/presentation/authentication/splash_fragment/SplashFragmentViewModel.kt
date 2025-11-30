package com.example.homework3.presentation.authentication.splash_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.datastore.AuthDataStore
import com.example.homework3.data.datastore.AuthDataStoreKeys
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

@HiltViewModel
class SplashFragmentViewModel @Inject constructor(private val authDataStore: AuthDataStore) :
    ViewModel() {
    private val _sideEffect = MutableSharedFlow<SplashSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()
    fun onEvent(event: SplashEvent) {
        when (event) {
            is SplashEvent.CheckAuthentication -> {
                checkUserAuthentication()
            }
        }
    }

    private fun checkUserAuthentication() {
        viewModelScope.launch {
            val token = authDataStore.readValue(AuthDataStoreKeys.USER_TOKEN_KEY).first()
            kotlinx.coroutines.delay(2000)
            val sideEffect = if (!token.isNullOrBlank()) {
                SplashSideEffect.NavigateToHome
            } else {
                SplashSideEffect.NavigateToLogin
            }
            _sideEffect.emit(sideEffect)
        }
    }
}