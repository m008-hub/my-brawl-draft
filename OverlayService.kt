package com.example.brawldraft

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private var overlayView: TextView? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        if (overlayView == null) {
            overlayView = TextView(this).apply {
                text = "Doporučení: ..."
                textSize = 18f
                setTextColor(android.graphics.Color.WHITE)
                setBackgroundColor(0x88000000.toInt())
                setPadding(24, 12, 24, 12)
            }

            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            ).apply {
                gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
                y = 100
            }

            windowManager.addView(overlayView, params)
        }

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        overlayView?.let { windowManager.removeView(it) }
        overlayView = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        private var instance: OverlayService? = null

        fun updateRecommendation(hero: String?) {
            instance?.overlayView?.post {
                instance?.overlayView?.text = "Doporučení: ${hero ?: "..."}"
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
