package com.example.bootlauncher

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log

class BootService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("BootService", "Service started")

        val handler = Handler(Looper.getMainLooper())

        // 1️⃣ اول AnyDesk (فاصله کمتر)
        handler.postDelayed({
            launchApp(
                "com.anydesk.anydeskandroid",
                "AnyDesk"
            )
        }, 3000) // ⬅ ۳ ثانیه بعد از بوت

        // 2️⃣ بعد RustDesk (با فاصله کمتر)
        handler.postDelayed({
            launchRustDeskForce()
            stopSelf()
        }, 5000) // ⬅ ۵ ثانیه بعد از AnyDesk

        return START_NOT_STICKY
    }

    private fun launchApp(packageName: String, tag: String) {
        try {
            val intent = packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                Log.d("BootService", "$tag launched")
            } else {
                Log.e("BootService", "$tag not found")
            }
        } catch (e: Exception) {
            Log.e("BootService", "Error launching $tag", e)
        }
    }

    private fun launchRustDeskForce() {
        try {
            val intent = packageManager.getLaunchIntentForPackage("com.carriez.flutter_hbb")
            if (intent != null) {
                intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TOP or
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
                )
                startActivity(intent)
                Log.d("BootService", "RustDesk FORCE launched")
            } else {
                Log.e("BootService", "RustDesk not found")
            }
        } catch (e: Exception) {
            Log.e("BootService", "Error launching RustDesk", e)
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
