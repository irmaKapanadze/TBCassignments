package com.example.homework3.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    @SerialName("avatar")
    val avatar: String,
    @SerialName("postDate")
    val postDate: Long,
    @SerialName("firstName")
    val firstName: String,
    @SerialName("lastName")
    val lastName: String,
    @SerialName("images")
    val images: List<String>,
    @SerialName("commentsCount")
    val commentsCount: Int,
    @SerialName("likesCount")
    val likesCount: Int,
    @SerialName("postDesc")
    val postDesc: String,
    @SerialName("canComment")
    val canComment: Boolean,
    @SerialName("canPostPhoto")
    val canPostPhoto: Boolean,
)