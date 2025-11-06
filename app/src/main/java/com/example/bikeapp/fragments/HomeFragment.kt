package com.example.bikeapp.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bikeapp.RideTrackingActivity
import com.example.bikeapp.adapters.RecentActivityAdapter
import com.example.bikeapp.databinding.FragmentHomeBinding
import com.example.bikeapp.models.Driver
import com.example.bikeapp.models.Ride
import com.example.bikeapp.models.RideStatus
import com.example.bikeapp.models.RideType

class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
        setupRecentActivity()
    }
    
    private fun setupClickListeners() {
        binding.bookRideCard.setOnClickListener {
            startActivity(Intent(requireContext(), RideTrackingActivity::class.java))
        }
        
        binding.sendParcelCard.setOnClickListener {
            startActivity(Intent(requireContext(), RideTrackingActivity::class.java))
        }
    }
    
    private fun setupRecentActivity() {
        val recentRides = listOf(
            Ride(
                id = "1",
                type = RideType.BIKE,
                origin = "Mall Road",
                destination = "Kashmir Point",
                fare = 8.50,
                distance = 5.2,
                status = RideStatus.COMPLETED,
                date = "June 12, 2024",
                time = "10:30 AM"
            ),
            Ride(
                id = "2",
                type = RideType.PARCEL,
                origin = "Pindi Point",
                destination = "Jhika Gali",
                fare = 5.00,
                distance = 3.8,
                status = RideStatus.COMPLETED,
                date = "June 11, 2024",
                time = "02:15 PM"
            )
        )
        
        binding.recentActivityRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recentActivityRecycler.adapter = RecentActivityAdapter(recentRides)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

