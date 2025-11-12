package com.example.homework3.authentication

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.LoginResponse
import com.example.homework3.RegisterResponse
import com.example.homework3.AuthRepository
import kotlinx.coroutines.launch
import retrofit2.Response

class AuthenticationViewModel(private val repository: AuthRepository) : ViewModel() {

    val loginResponse = MutableLiveData<Response<LoginResponse>>()
    val registerResponse = MutableLiveData<Response<RegisterResponse>>()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val response = repository.login(email, password)
            loginResponse.postValue(response)
        }
    }

    fun register(email: String, password: String) {
        viewModelScope.launch {
            val response = repository.register(email, password)
            registerResponse.postValue(response)
        }
    }
}