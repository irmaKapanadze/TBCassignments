package com.example.homework3.notifications

import android.util.Log
import com.example.homework3.R

enum class Channel(
    val id: String,
    val fcmType: String,
    val destinationId: Int,
    val notificationType: NotificationType,
) {
    USERS(
        id = "users_channel",
        fcmType = "users",
        destinationId = R.id.homeFragment,
        notificationType = NotificationType.DEFAULT
    ),
    PROFILE_INFO(
        id = "profile_info_channel",
        fcmType = "profile_info",
        destinationId = R.id.profileInfoFragment,
        notificationType = NotificationType.IMPORTANT
    );

    companion object {
        fun fromFcmType(type: String?): Channel {
            Log.d("PUSH_DEBUG", "Mapping type = $type")
            return values().firstOrNull { it.fcmType == type } ?: USERS
        }
    }
}