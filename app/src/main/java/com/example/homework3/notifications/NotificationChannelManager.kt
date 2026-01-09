package com.example.homework3.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

class NotificationChannelManager {

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val usersChannel = NotificationChannel(
                Channel.USERS.id,
                "Users notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifications about users screen"
            }

            val systemChannel = NotificationChannel(
                Channel.PROFILE_INFO.id,
                "System notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Important system notifications"
            }

            val manager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            manager.createNotificationChannel(usersChannel)
            manager.createNotificationChannel(systemChannel)
        }
    }
}
