package com.example.homework3.data.remote.model.story

import kotlinx.serialization.Serializable

@Serializable
data class StoryDto(
    val id:Int,
    val photo:String,
    val title:String
)