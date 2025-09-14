package com.ammar.i221267

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CameraActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_camera)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation
        setupNavigation()
    }
    
    private fun setupNavigation() {
        // Add back button functionality (tap on background to go back)
        findViewById<View>(R.id.backgroundImage).setOnClickListener {
            finish()
        }
        
        // Camera mode options
        val cameraModes = listOf("TYPE", "LIVE", "NORMAL", "BOOMERANG", "SUPERZOOM", "REWIND")
        // These would be individual TextViews in a real implementation
        // For now, we'll add a general click listener to the bottom options
        findViewById<View>(R.id.bottomOptions).setOnClickListener {
            // Camera mode selection functionality
        }
    }
}