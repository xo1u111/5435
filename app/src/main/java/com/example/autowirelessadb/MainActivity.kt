package com.example.autowirelessadb

import android.app.Activity
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            Settings.Global.putInt(contentResolver, "adb_enabled", 1)
            Settings.Global.putInt(contentResolver, "adb_wifi_enabled", 1)
            Toast.makeText(this, "Wireless debugging enabled", Toast.LENGTH_SHORT).show()
        } catch (e: SecurityException) {
            Toast.makeText(this, "Permission not granted yet", Toast.LENGTH_LONG).show()
        }
        finish()
    }
}
