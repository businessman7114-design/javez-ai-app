package com.javez.ai

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = TextView(this).apply {
            text = "JAVEZ AI Ready"
            textSize = 24f
            setPadding(48, 120, 48, 48)
        }
        setContentView(view)
    }
}
