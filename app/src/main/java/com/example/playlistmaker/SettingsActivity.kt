package com.example.playlistmaker

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.WindowCompat

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val bars = WindowCompat.getInsetsController(window, window.decorView)
        val lightTheme = !resources.getBoolean(R.bool.dark_mode)
        bars.isAppearanceLightStatusBars = lightTheme
        bars.isAppearanceLightNavigationBars = lightTheme

        val backButton = findViewById<ImageButton>(R.id.backButton)
        val themeSwitch = findViewById<SwitchCompat>(R.id.themeSwitch)
        val shareButton = findViewById<TextView>(R.id.shareButton)
        val supportButton = findViewById<TextView>(R.id.supportButton)
        val agreementButton = findViewById<TextView>(R.id.agreementButton)

        backButton.setOnClickListener {
            finish()
        }

        themeSwitch.setOnCheckedChangeListener { _, checked ->
            if (checked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "text/plain"
            shareIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.course_url))
            openIntent(Intent.createChooser(shareIntent, getString(R.string.share)))
        }

        supportButton.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO)
            emailIntent.data = Uri.parse("mailto:")
            val email = getString(R.string.support_email)
            emailIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.support_subject))
            emailIntent.putExtra(Intent.EXTRA_TEXT, getString(R.string.support_message))
            openIntent(emailIntent)
        }

        agreementButton.setOnClickListener {
            val link = Uri.parse(getString(R.string.agreement_url))
            openIntent(Intent(Intent.ACTION_VIEW, link))
        }
    }

    private fun openIntent(intent: Intent) {
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.no_app, Toast.LENGTH_SHORT).show()
        }
    }
}
