package com.example.homework3.notifications

import android.annotation.SuppressLint
import android.util.Log.d
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.navigation.NavDeepLinkBuilder
import com.example.homework3.R
import com.example.homework3.TBCActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        d("FCM_STEP_1", "Token received: $token")
    }

    override fun onMessageReceived(message: RemoteMessage) {
        d("PUSH_DEBUG", "FCM type = ${message.data["type"]}")

        val channel = Channel.fromFcmType(
            message.data["type"]
        )
        showNotification(
            channel = channel,
            title = message.data["title"] ?: "",
            text = message.data["body"] ?: ""
        )
    }


    @SuppressLint("MissingPermission")
    private fun showNotification(
        channel: Channel,
        title: String,
        text: String,
    ) {
        val pendingIntent = NavDeepLinkBuilder(applicationContext)
            .setGraph(R.navigation.nav_graph)
            .setDestination(channel.destinationId)
            .setComponentName(TBCActivity::class.java)
            .createPendingIntent()

        val notification = NotificationCompat.Builder(this, channel.id)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(text)
            .setPriority(
                if (channel.notificationType == NotificationType.IMPORTANT)
                    NotificationCompat.PRIORITY_HIGH
                else
                    NotificationCompat.PRIORITY_DEFAULT
            )
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(this)
            .notify(System.currentTimeMillis().toInt(), notification)
    }
}
