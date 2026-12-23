package com.example.autowirelessadb

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            try {
                Settings.Global.putInt(context.contentResolver, "adb_enabled", 1)
                Settings.Global.putInt(context.contentResolver, "adb_wifi_enabled", 1)
            } catch (e: SecurityException) { }
        }
    }
}
