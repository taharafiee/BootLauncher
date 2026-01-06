package com.example.bootlauncher

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // کمی صبر می‌کنیم تا سیستم کامل بالا بیاد
        handler.postDelayed({
            if (!isMyLauncherDefault()) {
                Log.d("Launcher", "Not default HOME → forcing chooser")
                forceHomeChooser()
            } else {
                Log.d("Launcher", "Already default HOME")
                launchAnyDeskWithDelay()
            }
        }, 1500)
    }

    /**
     * بررسی اینکه لانچر ما Home پیش‌فرض هست یا نه
     */
    private fun isMyLauncherDefault(): Boolean {
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
        }

        val resolveInfo = packageManager.resolveActivity(
            intent,
            PackageManager.MATCH_DEFAULT_ONLY
        )

        val currentHome = resolveInfo?.activityInfo?.packageName
        Log.d("Launcher", "Current HOME = $currentHome")

        return currentHome == packageName
    }

    /**
     * باز کردن صفحه انتخاب Home (Choose default launcher)
     */
    private fun forceHomeChooser() {
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_HOME)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        startActivity(intent)
    }

    /**
     * لانچ AnyDesk فقط وقتی Home اوکیه
     */
    private fun launchAnyDeskWithDelay() {
        handler.postDelayed({
            launchAnyDesk()
        }, 1000)
    }

    private fun launchAnyDesk() {
        try {
            val intent =
                packageManager.getLaunchIntentForPackage("com.anydesk.anydeskandroid")

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                Log.d("Launcher", "AnyDesk launched")
            } else {
                Log.e("Launcher", "AnyDesk not installed")
            }
        } catch (e: Exception) {
            Log.e("Launcher", "Error launching AnyDesk", e)
        }
    }
}
