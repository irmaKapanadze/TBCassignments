package com.example.homework3

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.datastore.PreferencesKey
import com.example.homework3.domain.use_case.datastore.SetPreferencesUseCase
import com.example.homework3.domain.use_case.token.TokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TBCViewModel @Inject constructor(
    private val setPreferencesUseCase: SetPreferencesUseCase,
    private val tokenUseCase: TokenUseCase
) : ViewModel() {
    fun loadToken() {
        viewModelScope.launch {
            val token = tokenUseCase()
            Log.d("FCM_STEP_2", "Token received in ViewModel: $token")
            setPreferencesUseCase(
                PreferencesKey.FCM_TOKEN,
                token
            )
        }
    }
}
