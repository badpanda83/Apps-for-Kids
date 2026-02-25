package com.brainbreak.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.brainbreak.LockScreenActivity
import com.brainbreak.R
import com.brainbreak.data.ParentSettings
import java.util.Timer
import java.util.TimerTask

class TimerService : Service() {

    private var timer: Timer? = null
    private lateinit var settings: ParentSettings

    override fun onCreate() {
        super.onCreate()
        settings = ParentSettings(this)
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> startTimer()
            ACTION_STOP -> stopTimer()
        }
        return START_STICKY
    }

    private fun startTimer() {
        settings.serviceEnabled = true
        startForeground(NOTIFICATION_ID, buildNotification())
        scheduleTimer()
    }

    private fun stopTimer() {
        settings.serviceEnabled = false
        timer?.cancel()
        timer = null
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun scheduleTimer() {
        timer?.cancel()
        timer = Timer()
        val intervalMs = settings.intervalMinutes * 60 * 1000L
        timer?.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                showLockScreen()
            }
        }, intervalMs, intervalMs)
    }

    private fun showLockScreen() {
        val intent = Intent(this, LockScreenActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        startActivity(intent)
    }

    private fun buildNotification() = NotificationCompat.Builder(this, CHANNEL_ID)
        .setContentTitle(getString(R.string.notification_title))
        .setContentText(getString(R.string.notification_text))
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setOngoing(true)
        .build()

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Brain Break Timer",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Keeps Brain Break running in the background"
        }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_START = "com.brainbreak.START_TIMER"
        const val ACTION_STOP = "com.brainbreak.STOP_TIMER"
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "brain_break_channel"
    }
}
