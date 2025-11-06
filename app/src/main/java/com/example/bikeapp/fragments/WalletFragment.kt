package com.example.bikeapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bikeapp.adapters.TransactionAdapter
import com.example.bikeapp.databinding.FragmentWalletBinding
import com.example.bikeapp.models.Transaction
import com.example.bikeapp.models.TransactionType

class WalletFragment : Fragment() {
    
    private var _binding: FragmentWalletBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWalletBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupTransactions()
    }
    
    private fun setupTransactions() {
        val transactions = listOf(
            Transaction(
                id = "1",
                type = TransactionType.TOP_UP,
                amount = 20.00,
                date = "June 12, 2024",
                description = "Top Up"
            ),
            Transaction(
                id = "2",
                type = TransactionType.RIDE_PAYMENT,
                amount = -8.50,
                date = "June 11, 2024",
                description = "Ride Payment"
            ),
            Transaction(
                id = "3",
                type = TransactionType.FOOD_DELIVERY,
                amount = -12.00,
                date = "June 10, 2024",
                description = "Food Delivery"
            )
        )
        
        binding.transactionsRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.transactionsRecycler.adapter = TransactionAdapter(transactions)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

