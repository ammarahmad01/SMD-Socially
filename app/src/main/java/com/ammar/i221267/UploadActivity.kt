package com.ammar.i221267

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class UploadActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_upload)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation
        setupNavigation()
    }
    
    private fun setupNavigation() {
        // Cancel button navigation
        findViewById<TextView>(R.id.cancel).setOnClickListener {
            finish()
        }
        
        // Next button navigation
        findViewById<TextView>(R.id.next).setOnClickListener {
            val intent = Intent(this, StoryPostActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Bottom navigation options
        findViewById<TextView>(R.id.library).setOnClickListener {
            // Library functionality
        }
        
        findViewById<TextView>(R.id.photo).setOnClickListener {
            // Photo functionality
        }
        
        findViewById<TextView>(R.id.video).setOnClickListener {
            // Video functionality
        }
    }
}