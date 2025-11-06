package com.example.bikeapp.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.bikeapp.R
import com.example.bikeapp.databinding.ItemTransactionBinding
import com.example.bikeapp.models.Transaction
import com.example.bikeapp.models.TransactionType

class TransactionAdapter(
    private val transactions: List<Transaction>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {
    
    inner class TransactionViewHolder(private val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(transaction: Transaction) {
            binding.apply {
                transactionType.text = transaction.description
                transactionDate.text = transaction.date
                
                val amountText = if (transaction.amount >= 0) {
                    "+$${String.format("%.2f", transaction.amount)}"
                } else {
                    "-$${String.format("%.2f", -transaction.amount)}"
                }
                transactionAmount.text = amountText
                
                val amountColor = if (transaction.amount >= 0) {
                    ContextCompat.getColor(binding.root.context, R.color.primary_green)
                } else {
                    ContextCompat.getColor(binding.root.context, R.color.text_dark)
                }
                transactionAmount.setTextColor(amountColor)
                
                transactionIcon.setImageResource(
                    when (transaction.type) {
                        TransactionType.TOP_UP -> R.drawable.ic_wallet
                        TransactionType.RIDE_PAYMENT -> R.drawable.ic_bike
                        TransactionType.PARCEL_PAYMENT -> R.drawable.ic_parcel
                        TransactionType.FOOD_DELIVERY -> R.drawable.ic_parcel
                    }
                )
            }
        }
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransactionViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(transactions[position])
    }
    
    override fun getItemCount() = transactions.size
}

