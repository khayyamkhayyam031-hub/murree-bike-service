package com.example.bikeapp.models

data class Ride(
    val id: String = "",
    val type: RideType = RideType.BIKE,
    val origin: String = "",
    val destination: String = "",
    val fare: Double = 0.0,
    val distance: Double = 0.0,
    val status: RideStatus = RideStatus.PENDING,
    val date: String = "",
    val time: String = "",
    val driver: Driver? = null
)

enum class RideType {
    BIKE, PARCEL
}

enum class RideStatus {
    PENDING, ONGOING, COMPLETED, CANCELLED
}

data class Driver(
    val name: String = "",
    val rating: Double = 0.0,
    val vehicle: String = "",
    val phone: String = ""
)

