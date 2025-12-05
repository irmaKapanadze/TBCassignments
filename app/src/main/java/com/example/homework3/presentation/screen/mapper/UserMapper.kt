package com.example.homework3.presentation.screen.mapper

import com.example.homework3.domain.models.User
import com.example.homework3.presentation.screen.models.UserPresentation
import java.util.Date

fun User.toPresentation(): UserPresentation {
    return UserPresentation(
        id = id,
        fullName = fullName,
        email = email,
        activationStatus = activationStatus,
        lastActiveDescription = lastActiveDescription,
        lastActiveEpoch = lastActiveEpoch,
        profileImageUrl = profileImageUrl
    )
}

fun UserPresentation.getDisplayLastActive(): String {
    return if (lastActiveEpoch > 0L) {
        val date = Date(lastActiveEpoch * 1000)
        val sdf = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
        sdf.format(date)
    } else {
        "Never active"
    }
}

fun List<User>.toPresentation(): List<UserPresentation> =
    map { it.toPresentation() }