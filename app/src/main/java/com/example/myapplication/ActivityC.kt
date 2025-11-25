package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt

class ActivityC : AppCompatActivity() {
    private lateinit var openActivityAButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        setContentView(R.layout.activity_c)

        openActivityAButton = findViewById(R.id.openActivityAButton)

        openActivityAButton.setOnClickListener {
            openActivityA()
        }

        window.decorView.setBackgroundColor("#4CAF50".toColorInt())
    }

    private fun openActivityA() {
        val intent = Intent(this, MainActivity::class.java)

        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP

        startActivity(intent)
    }
}