package com.ammar.i221267

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditStoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_story)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation
        setupNavigation()
    }
    
    private fun setupNavigation() {
        // Bottom navigation options
        val bottomNav = findViewById<View>(R.id.bottom_nav)
        
        // Activity button
        bottomNav.findViewById<View>(0).setOnClickListener {
            val intent = Intent(this, NotificationFActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Create button
        bottomNav.findViewById<View>(1).setOnClickListener {
            val intent = Intent(this, UploadActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Create Post button
        bottomNav.findViewById<View>(2).setOnClickListener {
            val intent = Intent(this, UploadActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Browse button
        bottomNav.findViewById<View>(3).setOnClickListener {
            val intent = Intent(this, ExploreActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Send button
        bottomNav.findViewById<View>(4).setOnClickListener {
            val intent = Intent(this, MessageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // More button
        bottomNav.findViewById<View>(5).setOnClickListener {
            val intent = Intent(this, MyProfileActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Tap on story image to go back
        findViewById<View>(R.id.story_image).setOnClickListener {
            finish()
        }
    }
}