package com.example.bikeapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.bikeapp.R
import com.example.bikeapp.databinding.ItemRecentActivityBinding
import com.example.bikeapp.models.Ride
import com.example.bikeapp.models.RideType

class RecentActivityAdapter(
    private val rides: List<Ride>
) : RecyclerView.Adapter<RecentActivityAdapter.RideViewHolder>() {
    
    inner class RideViewHolder(private val binding: ItemRecentActivityBinding) :
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(ride: Ride) {
            binding.apply {
                rideType.text = if (ride.type == RideType.BIKE) "Ride" else "Parcel Delivery"
                rideDate.text = "${ride.date} - ${ride.time}"
                fareAmount.text = "$${String.format("%.2f", ride.fare)}"
                origin.text = ride.origin
                destination.text = ride.destination
                
                rideIcon.setImageResource(
                    if (ride.type == RideType.BIKE) R.drawable.ic_bike else R.drawable.ic_parcel
                )
            }
        }
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RideViewHolder {
        val binding = ItemRecentActivityBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RideViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: RideViewHolder, position: Int) {
        holder.bind(rides[position])
    }
    
    override fun getItemCount() = rides.size
}

