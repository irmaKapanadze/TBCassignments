package com.example.homework3.data.mapper

import com.example.homework3.data.network.models.UsersDto
import com.example.homework3.domain.model.GetUsers

fun UsersDto.toDomain(): GetUsers {
    return GetUsers(
        page = page,
        perPage = perPage,
        total = total,
        totalPages = totalPages,
        data = data.map { u ->
            GetUsers.GetUser(
                id = u.id,
                email = u.email,
                firstName = u.firstName,
                lastName = u.lastName,
                avatar = u.avatar
            )
        }
    )
}