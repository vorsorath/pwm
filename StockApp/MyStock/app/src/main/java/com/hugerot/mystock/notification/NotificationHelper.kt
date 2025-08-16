package com.hugerot.mystock.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.gestiondestock.R
import com.hugerot.mystock.R // Assurez-vous d'avoir une icône dans res/drawable

/**
 * Classe utilitaire pour gérer la création du canal de notification
 * et l'envoi des notifications locales.
 */
class NotificationHelper(private val context: Context) {

    private val CHANNEL_ID = "stock_alert_channel"
    private val NOTIFICATION_ID_BASE = 1000

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        // La création du canal n'est nécessaire que pour Android 8.0 (API 26) et plus
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Alertes de Stock"
            val descriptionText = "Notifications pour les niveaux de stock bas ou épuisés"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            // Enregistrer le canal avec le système
            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun sendNotification(title: String, content: String) {
        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground) // Remplacez par votre icône
            .setContentTitle(title)
            .setContentText(content)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(context)) {
            // La permission est requise à partir d'Android 13 (API 33)
            if (ActivityCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // Si la permission n'est pas accordée, on ne fait rien.
                // Dans une vraie app, il faudrait la demander à l'utilisateur.
                return
            }
            // Génère un ID unique pour chaque notification pour qu'elles ne s'écrasent pas
            val notificationId = NOTIFICATION_ID_BASE + System.currentTimeMillis().toInt()
            notify(notificationId, builder.build())
        }
    }
}
