package com.ammar.i221267

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation
        setupNavigation()
    }
    
    private fun setupNavigation() {
        // Clear button
        findViewById<TextView>(R.id.tv_clear).setOnClickListener {
            // Clear search functionality
        }
        
        // Tab navigation
        findViewById<TextView>(R.id.tab_top).setOnClickListener {
            // Already on top tab
        }
        
        findViewById<TextView>(R.id.tab_accounts).setOnClickListener {
            // Switch to accounts tab
        }
        
        findViewById<TextView>(R.id.tab_tags).setOnClickListener {
            // Switch to tags tab
        }
        
        findViewById<TextView>(R.id.tab_places).setOnClickListener {
            // Switch to places tab
        }
        
        // Search result items navigation
        findViewById<View>(R.id.first).setOnClickListener {
            val intent = Intent(this, OtherProfileActivity::class.java)
            startActivity(intent)
        }
        
        findViewById<View>(R.id.second).setOnClickListener {
            // Navigate to hashtag page
        }
    }
}