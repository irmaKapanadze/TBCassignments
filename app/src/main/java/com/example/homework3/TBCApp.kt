package com.example.homework3

import android.app.Application
import com.example.homework3.notifications.NotificationChannelManager
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class TBCApp:Application () {
    override fun onCreate() {
        super.onCreate()
        NotificationChannelManager().createNotificationChannels(applicationContext)
    }
}