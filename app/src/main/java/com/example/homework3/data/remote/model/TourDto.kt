package com.example.homework3.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class TourDto(
    val title:String,
    val location: String,
    val number: Int,
    val photo: String,
    val price: Int,
    val stars: Int
)