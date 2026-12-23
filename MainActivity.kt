package com.example.brawldraft

import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {

    private lateinit var projectionManager: MediaProjectionManager

    private val projectionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val intent = Intent(this, ScreenCaptureService::class.java).apply {
                putExtra("resultCode", result.resultCode)
                putExtra("data", result.data)
            }
            startForegroundService(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        projectionManager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val status = TextView(this).apply {
            text = "Klikni na Start a povol snímání obrazovky"
            textSize = 16f
        }

        val startBtn = Button(this).apply {
            text = "Start"
            setOnClickListener {
                val intent = projectionManager.createScreenCaptureIntent()
                projectionLauncher.launch(intent)
            }
        }

        val overlayBtn = Button(this).apply {
            text = "Zobrazit plovoucí okno"
            setOnClickListener {
                startService(Intent(this@MainActivity, OverlayService::class.java))
            }
        }

        layout.addView(status)
        layout.addView(startBtn)
        layout.addView(overlayBtn)
        setContentView(layout)
    }
}
