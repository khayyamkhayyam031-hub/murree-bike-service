package com.example.bikeapp.models

data class Transaction(
    val id: String = "",
    val type: TransactionType = TransactionType.RIDE_PAYMENT,
    val amount: Double = 0.0,
    val date: String = "",
    val description: String = ""
)

enum class TransactionType {
    TOP_UP, RIDE_PAYMENT, PARCEL_PAYMENT, FOOD_DELIVERY
}

