package com.example.homework3.presentation.authentication.users_fragment.mapper

import androidx.paging.PagingData
import androidx.paging.map
import com.example.homework3.domain.model.GetUsers
import com.example.homework3.presentation.authentication.users_fragment.UserModel

fun PagingData<GetUsers.GetUser>.toPresentation(): PagingData<UserModel.User> {
    return this.map { user ->
        UserModel.User(
            id = user.id,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName,
            avatar = user.avatar.orEmpty()
        )
    }
}