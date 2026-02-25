package com.brainbreak.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.brainbreak.data.ParentSettings

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val settings = ParentSettings(context)
            if (settings.serviceEnabled) {
                val serviceIntent = Intent(context, TimerService::class.java).apply {
                    action = TimerService.ACTION_START
                }
                context.startForegroundService(serviceIntent)
            }
        }
    }
}
