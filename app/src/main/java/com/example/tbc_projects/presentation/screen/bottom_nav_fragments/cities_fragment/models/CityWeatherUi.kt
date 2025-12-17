package com.example.tbc_projects.presentation.screen.bottom_nav_fragments.cities_fragment.models

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class CityWeatherUi(
    val id: String,
    val city: String,
    val country: String,
    val condition: String,
    val season: String,
    val temperature: Int,
    val humidity: Int,
    val lat: Double,
    val lng: Double,
): Parcelable