package com.example.homework3.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StoryDto(
    @SerialName("title")
    val title: String,
    @SerialName("cover")
    val cover: String,
)