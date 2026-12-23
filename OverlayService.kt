package com.example.brawldraft

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private var overlayView: LinearLayout? = null
    private var contentView: TextView? = null

    override fun onCreate() {
        super.onCreate()
        instance = this
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        if (overlayView == null) {
            val layout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(0x88000000.toInt())
                setPadding(24, 12, 24, 12)
            }

            contentView = TextView(this).apply {
                text = "Doporučení: ..."
                textSize = 16f
                setTextColor(android.graphics.Color.WHITE)
            }

            layout.addView(contentView)

            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            ).apply {
                gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
                y = 80
            }

            windowManager.addView(layout, params)
            overlayView = layout
        }

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        overlayView?.let { windowManager.removeView(it) }
        overlayView = null
        contentView = null
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        private var instance: OverlayService? = null

        fun updateRecommendations(heroes: List<String>) {
            instance?.contentView?.post {
                val text = if (heroes.isEmpty()) {
                    "Doporučení: ..."
                } else {
                    "Doporučení:\n" + heroes.mapIndexed { i, h ->
                        "${i + 1}. $h"
                    }.joinToString("\n")
                }
                instance?.contentView?.text = text
            }
        }
    }
}
