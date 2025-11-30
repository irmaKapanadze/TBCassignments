package com.example.homework3.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UsersDto(
    val page:Int,
    @SerialName("per_page")
    val perPage:Int,
    val total:Int,
    @SerialName("total_pages")
    val totalPages:Int,
    val data:List<UserModelDto>
) {
    @Serializable
    data class UserModelDto(
        @SerialName("id")
        val id: Int,

        @SerialName("email")
        val email: String,

        @SerialName("first_name")
        val firstName: String,

        @SerialName("last_name")
        val lastName: String,

        @SerialName("avatar")
        val avatar: String?
    )
}