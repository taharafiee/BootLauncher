package com.example.bootlauncher

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.util.Log

class RustDeskBootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d("RustDeskBootReceiver", "BOOT_COMPLETED received")

            // تاخیر هوشمند مخصوص Flutter / Rockchip
            Handler(Looper.getMainLooper()).postDelayed({

                val launchIntent =
                    context.packageManager.getLaunchIntentForPackage("com.carriez.flutter_hbb")

                if (launchIntent != null) {
                    launchIntent.addFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                Intent.FLAG_ACTIVITY_SINGLE_TOP
                    )
                    context.startActivity(launchIntent)
                    Log.d("RustDeskBootReceiver", "RustDesk launched after boot")
                } else {
                    Log.e("RustDeskBootReceiver", "RustDesk not found")
                }

            }, 5000) // ⬅ ۱۲ ثانیه (کم‌تر از ۱۵، امن‌تر از ۸)
        }
    }
}
