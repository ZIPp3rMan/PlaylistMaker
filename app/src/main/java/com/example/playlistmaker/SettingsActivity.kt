package com.example.playlistmaker

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val bars = WindowCompat.getInsetsController(window, window.decorView)
        val lightTheme = !resources.getBoolean(R.bool.dark_mode)
        bars.isAppearanceLightStatusBars = lightTheme
        bars.isAppearanceLightNavigationBars = lightTheme

        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            finish()
        }
    }
}
