package com.example.shopapp

import android.os.Bundle
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    private lateinit var switchNotifications: Switch
    private lateinit var switchDarkMode: Switch
    private lateinit var tvAppVersion: TextView
    private lateinit var tvBack: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        switchNotifications = findViewById(R.id.switchNotifications)
        switchDarkMode = findViewById(R.id.switchDarkMode)
        tvAppVersion = findViewById(R.id.tvAppVersion)
        tvBack = findViewById(R.id.tvBack)

        tvAppVersion.text = "App Version: 1.0.0"

        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Notifications enabled" else "Notifications disabled"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            // TODO: Persist setting via SharedPreferences
        }

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Dark mode on" else "Dark mode off"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            // TODO: Apply AppCompatDelegate.setDefaultNightMode(...)
        }

        tvBack.setOnClickListener { finish() }
    }
}
