package com.example.assignment2notesmediamanager

/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: Foreground Service that shows notification after 5-10 second delay.
 */


import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import com.example.assignment2notesmediamanager.MainActivity
import com.example.assignment2notesmediamanager.R

class ReminderService : Service() {
    private val handler = Handler(Looper.getMainLooper())

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        handler.postDelayed({
            showNotification()
            stopSelf()
        }, 5000) // 5 second delay
        return START_NOT_STICKY
    }

    private fun showNotification() {
        createNotificationChannel()
        val notification = NotificationCompat.Builder(this, "reminder_channel")
            .setContentTitle("Don't forget your notes!")
            .setContentText("You have important notes to review.")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setAutoCancel(true)
            .build()

        startForeground(1, notification)
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "reminder_channel",
                "Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        fun startService(context: android.content.Context) {
            val intent = Intent(context, ReminderService::class.java)
            context.startForegroundService(intent)
        }
    }
}
