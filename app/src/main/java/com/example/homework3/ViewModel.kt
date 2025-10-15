package com.example.homework3


import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val _foundUser = MutableLiveData<User?>(null)
    val foundUser: LiveData<User?> = _foundUser
    private val _message = MutableLiveData<String?>(null)
    val message: LiveData<String?> = _message


    fun searchUserByEmail(email: String) {
        _message.value = null
        _foundUser.value = null

        viewModelScope.launch {
            val user = UserDataManager.findUserByEmail(email)

            _foundUser.value = user

            if (user == null) {
                _message.value = "User not found"
            }
        }
    }

    fun addNewUser(firstName: String, lastName: String, address: String, email: String) {
        viewModelScope.launch {
            val newUser = User(
                id = (UserDataManager.getUsers().maxOfOrNull { it.id } ?: 0) + 1,
                firstName = firstName,
                lastName = lastName,
                birthday = System.currentTimeMillis().toString(),
                address = address,
                email = email
            )

            if (UserDataManager.addNewUser(newUser)) {
                _message.value = "customer was added succesfully!"
            } else {
                _message.value = "customer could not be added."
            }
        }
    }
}
