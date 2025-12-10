/**
 * Course code and lab number: MAD201
 * Your full name:Ramandeep Singh
 * Student ID: A00194321
 * Date of Submission: December 10, 2025
 * Description: MainActivity hosts fragments and handles SharedPreferences, theme, and service startup.
 */

package com.example.assignment2notesmediamanager

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.assignment2notesmediamanager.databinding.ActivityMainBinding
import com.example.assignment2notesmediamanager.ReminderService
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load preferences and apply theme first
        loadPreferences()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Start reminder service
        startReminderService()

        // Setup bottom navigation
        setupBottomNavigation()
    }

    private fun loadPreferences() {
        val prefs = getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
        val username = prefs.getString("username", "User") ?: "User"
        val isDarkTheme = prefs.getBoolean("dark_theme", false)

        // Apply theme
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

        // Set username in toolbar if exists
        supportActionBar?.title = "Notes - $username"
    }

    private fun setupBottomNavigation() {
        val navController = findNavController(R.id.nav_host_fragment)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        bottomNav.setupWithNavController(navController)
    }

    private fun startReminderService() {
        val serviceIntent = Intent(this, ReminderService::class.java)
        ContextCompat.startForegroundService(this, serviceIntent)
        Toast.makeText(this, "Reminder service started", Toast.LENGTH_SHORT).show()
    }

    companion object {
        fun savePreferences(context: Context, username: String, darkTheme: Boolean) {
            val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            prefs.edit()
                .putString("username", username)
                .putBoolean("dark_theme", darkTheme)
                .apply()
        }
    }
}
