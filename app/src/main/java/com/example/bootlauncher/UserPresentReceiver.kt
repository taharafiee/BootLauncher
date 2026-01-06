package com.example.bootlauncher

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class UserPresentReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_USER_PRESENT) {
            Log.d("UserPresentReceiver", "Device unlocked (USER_PRESENT)")

            val launchIntent =
                context.packageManager.getLaunchIntentForPackage("com.carriez.flutter_hbb")

            if (launchIntent != null) {
                launchIntent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TOP
                )
                context.startActivity(launchIntent)
                Log.d("UserPresentReceiver", "RustDesk launched after unlock")
            } else {
                Log.e("UserPresentReceiver", "RustDesk not found")
            }
        }
    }
}
