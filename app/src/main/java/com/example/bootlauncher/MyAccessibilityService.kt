package com.example.bootlauncher

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.content.Intent
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class MyAccessibilityService : AccessibilityService() {

    private val handler = Handler(Looper.getMainLooper())
    private var started = false

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        val pkg = event.packageName?.toString() ?: return
        if (pkg != "com.carriez.flutter_hbb") return   // RustDesk

        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        if (started) return
        started = true

        Log.d("ACC", "RustDesk ready -> automation start")

        // 1️⃣ Share Screen
        handler.postDelayed({ tap(670f, 1802f, "share-1") }, 400)
        handler.postDelayed({ tap(670f, 1802f, "share-2") }, 800)

        // 2️⃣ Enable Service
        handler.postDelayed({ tap(280.7f, 284.8f, "enable-service") }, 1600)

        // 3️⃣ OK
        handler.postDelayed({ tap(896.2f, 1014.5f, "ok-dialog") }, 2800)

        // 4️⃣ 🚀 باز کردن CharitySolutionApp
        handler.postDelayed({
            launchCharityApp()
        }, 4200)
    }

    private fun tap(x: Float, y: Float, tag: String) {
        val path = Path().apply { moveTo(x, y) }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 120))
            .build()

        dispatchGesture(gesture, null, null)
        Log.d("ACC", "Tap $tag at ($x,$y)")
    }

    private fun launchCharityApp() {
        try {
            val intent =
                packageManager.getLaunchIntentForPackage("com.nikukiosk.charity")

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                Log.d("ACC", "CharitySolutionApp launched")
            } else {
                Log.e("ACC", "CharitySolutionApp not found")
            }
        } catch (e: Exception) {
            Log.e("ACC", "Error launching CharitySolutionApp", e)
        }
    }

    override fun onInterrupt() {}
}
