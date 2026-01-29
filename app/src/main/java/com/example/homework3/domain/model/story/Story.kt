package com.example.homework3.domain.model.story

import kotlinx.serialization.Serializable


data class Story(
    val id:Int,
    val photo:String,
    val title:String
)