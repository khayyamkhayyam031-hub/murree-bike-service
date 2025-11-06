package com.example.bikeapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bikeapp.databinding.ActivityRideTrackingBinding

class RideTrackingActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRideTrackingBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRideTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.backButton.setOnClickListener {
            finish()
        }
        
        binding.helpButton.setOnClickListener {
            Toast.makeText(this, "Help clicked", Toast.LENGTH_SHORT).show()
        }
        
        binding.callRiderButton.setOnClickListener {
            Toast.makeText(this, "Calling rider...", Toast.LENGTH_SHORT).show()
        }
        
        binding.messageButton.setOnClickListener {
            Toast.makeText(this, "Opening message...", Toast.LENGTH_SHORT).show()
        }
        
        binding.riderInfoCard.setOnClickListener {
            startActivity(Intent(this, RideDetailsActivity::class.java))
        }
    }
}

