package com.example.bikeapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bikeapp.adapters.RecentActivityAdapter
import com.example.bikeapp.databinding.FragmentMyRidesBinding
import com.example.bikeapp.models.Ride
import com.example.bikeapp.models.RideStatus
import com.example.bikeapp.models.RideType

class MyRidesFragment : Fragment() {
    
    private var _binding: FragmentMyRidesBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMyRidesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRidesList()
    }
    
    private fun setupRidesList() {
        val rides = listOf(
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
            ),
            Ride(
                id = "3",
                type = RideType.BIKE,
                origin = "Cecil Hotel",
                destination = "Ayubia National Park",
                fare = 12.25,
                distance = 8.5,
                status = RideStatus.COMPLETED,
                date = "June 10, 2024",
                time = "07:00 PM"
            )
        )
        
        binding.ridesRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.ridesRecycler.adapter = RecentActivityAdapter(rides)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

