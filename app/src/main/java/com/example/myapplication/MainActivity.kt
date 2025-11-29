package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    companion object {
        const val COLOR = "color"
    }

    private lateinit var colorEditText: EditText
    private lateinit var generateColorButton: Button
    private lateinit var openActivityBButton: Button

    private var curColor: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_main)

        colorEditText = findViewById(R.id.colorEditText)
        generateColorButton = findViewById(R.id.generateColorButton)
        openActivityBButton = findViewById(R.id.openActivityBButton)

        val colorStr: String? = savedInstanceState?.getString(COLOR)
        colorEditText.setText(colorStr)

        generateColorButton.setOnClickListener {
            genRandomColor()
        }
        openActivityBButton.setOnClickListener {
            openActivityB()
        }

        window.decorView.setBackgroundColor("#888888".toColorInt())
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(COLOR, colorEditText.text.toString())
    }

    @SuppressLint("SetTextI18n")
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        colorEditText.setText("new intent called")
    }

    private fun openActivityB() {
        val intent = Intent(this, ActivityB::class.java)

        val colorStr = colorEditText.text.toString().trim()
        if (colorStr.isNotEmpty() && isValidColor(colorStr)) {
            intent.putExtra(COLOR, colorStr)

            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        }
    }

    private fun genRandomColor() {
        val color = String.format("#%06X", Random.nextInt(0xFFFFFF + 1))
        curColor = color
        colorEditText.setText(color)
    }

    private fun isValidColor(colorStr: String): Boolean {
        return try {
            colorStr.toColorInt()
            true
        } catch (e: IllegalArgumentException) {
            Toast.makeText(this, "Bad color", Toast.LENGTH_SHORT).show()
            false
        }
    }
}