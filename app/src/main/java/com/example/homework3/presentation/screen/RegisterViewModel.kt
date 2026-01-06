package com.example.homework3.presentation.screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.repository.RegisterRepositoryImpl
import com.example.homework3.domain.model.RegisterRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    val registerRepo: RegisterRepositoryImpl
): ViewModel(){
    fun register(request: RegisterRequest) {
        viewModelScope.launch {
            registerRepo.registerUser(request).collect {
                Log.d("RegisterVM", it.toString())
            }
        }
    }
}