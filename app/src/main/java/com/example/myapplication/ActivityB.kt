package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt

class ActivityB : AppCompatActivity() {
    private lateinit var openActivityCButton: Button
    private var backgroundColor: Int = Color.TRANSPARENT

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        setContentView(R.layout.activity_b)

        openActivityCButton = findViewById(R.id.openActivityCButton)

        openActivityCButton.setOnClickListener {
            openActivityC()
        }

        val colorStr = intent.getStringExtra(MainActivity.COLOR)

        if (colorStr != null)
        {
            if (isValidColor(colorStr)) {
                backgroundColor = colorStr.toColorInt()
                window.decorView.setBackgroundColor(backgroundColor)
            }
        }
    }

    private fun openActivityC() {
        val intent = Intent(this, ActivityC::class.java)
        startActivity(intent)
    }

    private fun isValidColor(colorStr: String): Boolean {
        return try {
            colorStr.toColorInt()
            true
        } catch (e: IllegalArgumentException) {
            false
        }
    }
}