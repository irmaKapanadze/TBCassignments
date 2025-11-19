package com.example.homework3.presentation.authentication.home_page_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.homework3.data.auth.models.User
import com.example.homework3.data.network.UsersRepository
import kotlinx.coroutines.flow.asStateFlow
import com.example.homework3.data.network.RetrofitClient
import com.example.homework3.App

class HomeFragmentViewModel:ViewModel(){
    private val repository = UsersRepository(App.retrofitClient.usersService)

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    fun loadUsers() {
        viewModelScope.launch {
            repository.getUsers().collect { userList ->
                _users.value = userList
            }
        }
    }
}