package com.example.homework3.presentation.authentication.users_fragment

import androidx.paging.PagingData

data class UserState(
    val isLoading: Boolean = false,
    val users: PagingData<UserModel.User>? = null
)