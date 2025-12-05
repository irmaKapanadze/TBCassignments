package com.example.homework3.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationDto(
    @SerialName("location")
    val location: String,
    @SerialName("altitude_m")
    val altitude_m: Int,
    @SerialName("title")
    val title: String,
    @SerialName("image")
    val image: String,
    @SerialName("stars")
    val stars: Int,
)