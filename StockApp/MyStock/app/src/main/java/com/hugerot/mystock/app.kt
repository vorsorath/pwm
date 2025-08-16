package com.hugerot.mystock

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            "stock_channel", // ID du channel (à réutiliser quand tu envoies une notif)
            "Stock Notifications", // Nom visible par l’utilisateur
            NotificationManager.IMPORTANCE_DEFAULT
        )
        channel.description = "Notifications liées au suivi du stock"

        val manager = getSystemService(NotificationManager::class.java)
        manager?.createNotificationChannel(channel)
    }
}
