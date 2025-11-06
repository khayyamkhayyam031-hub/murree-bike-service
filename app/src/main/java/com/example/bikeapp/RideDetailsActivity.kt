package com.example.bikeapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bikeapp.databinding.ActivityRideDetailsBinding

class RideDetailsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRideDetailsBinding
    private var selectedPayment = "cash"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRideDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.backButton.setOnClickListener {
            finish()
        }
        
        binding.cashOption.setOnClickListener {
            selectedPayment = "cash"
            updatePaymentSelection()
        }
        
        binding.walletOption.setOnClickListener {
            selectedPayment = "wallet"
            updatePaymentSelection()
        }
        
        binding.callIcon.setOnClickListener {
            Toast.makeText(this, "Calling driver...", Toast.LENGTH_SHORT).show()
        }
        
        binding.confirmRideButton.setOnClickListener {
            Toast.makeText(
                this,
                "Ride confirmed! Payment method: $selectedPayment",
                Toast.LENGTH_LONG
            ).show()
            finish()
        }
    }
    
    private fun updatePaymentSelection() {
        // Update UI based on selection (in a real app, you'd use data binding or view state)
        Toast.makeText(this, "Selected: $selectedPayment", Toast.LENGTH_SHORT).show()
    }
}

