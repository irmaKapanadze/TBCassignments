package com.example.homework3.screen.users

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Users(
    var name: String, var lastName: String, var age: Int,
    val email: String
) : Parcelable