package com.example.bikeapp.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.bikeapp.LoginActivity
import com.example.bikeapp.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.logoutButton.setOnClickListener {
            logout()
        }
        
        binding.editName.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Name clicked", Toast.LENGTH_SHORT).show()
        }
        
        binding.editPhone.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Phone clicked", Toast.LENGTH_SHORT).show()
        }
        
        binding.editEmail.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Email clicked", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun logout() {
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

