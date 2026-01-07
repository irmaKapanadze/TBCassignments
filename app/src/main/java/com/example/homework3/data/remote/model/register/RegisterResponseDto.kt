package com.example.homework3.data.remote.model.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterResponseDto (
    val id:Int,
    val token:String
)