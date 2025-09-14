package com.ammar.i221267

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        // Set up navigation
        setupNavigation()
    }
    
    private fun setupNavigation() {
        // Camera button in top bar
        findViewById<ImageView>(R.id.camera).setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        // Bottom navigation
        val bottomNavViews = listOf(
            findViewById<ImageView>(R.id.home),
            findViewById<ImageView>(R.id.search),
            findViewById<ImageView>(R.id.add),
            findViewById<ImageView>(R.id.love),
            findViewById<ImageView>(R.id.pro)
        )
        
        // Set click listeners for bottom navigation
        bottomNavViews[0].setOnClickListener {
            // Already on home, do nothing or refresh
        }
        
        bottomNavViews[1].setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        bottomNavViews[2].setOnClickListener {
            val intent = Intent(this, UploadActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        bottomNavViews[3].setOnClickListener {
            val intent = Intent(this, NotificationFActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
        
        bottomNavViews[4].setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }
    
    override fun onBackPressed() {
        // Show toast and exit app after double back press
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            super.onBackPressed()
            return
        } else {
            Toast.makeText(this, "Press back again to exit", Toast.LENGTH_SHORT).show()
        }
        backPressedTime = System.currentTimeMillis()
    }
    
    private var backPressedTime: Long = 0
}