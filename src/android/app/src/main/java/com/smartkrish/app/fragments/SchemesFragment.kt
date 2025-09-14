package com.smartkrish.app.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.smartkrish.app.R
import com.smartkrish.app.adapters.SchemesAdapter
import com.smartkrish.app.models.Scheme

class SchemesFragment : Fragment() {
    
    private lateinit var schemesRecyclerView: RecyclerView
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_schemes, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSchemesRecyclerView(view)
    }
    
    private fun setupSchemesRecyclerView(view: View) {
        schemesRecyclerView = view.findViewById(R.id.schemes_recyclerview)
        
        val schemes = listOf(
            Scheme(
                "PM-KISAN Samman Nidhi",
                "Direct income support of ₹6000 per year to farmers",
                "Active",
                "₹6,000/year",
                "All landholding farmer families"
            ),
            Scheme(
                "Pradhan Mantri Fasal Bima Yojana",
                "Crop insurance scheme providing financial support to farmers",
                "Active",
                "Premium varies",
                "All farmers growing notified crops"
            ),
            Scheme(
                "Kisan Credit Card (KCC)",
                "Provides adequate and timely credit support from the banking system",
                "Active",
                "Up to ₹3 lakhs",
                "Farmers engaged in agriculture and allied activities"
            ),
            Scheme(
                "Soil Health Card Scheme",
                "Provides soil health cards to farmers with nutrient status",
                "Active",
                "Free",
                "All farmers"
            ),
            Scheme(
                "National Agriculture Market (e-NAM)",
                "Online trading platform for agricultural commodities",
                "Active",
                "Free registration",
                "Farmers, traders, and buyers"
            ),
            Scheme(
                "Paramparagat Krishi Vikas Yojana",
                "Promotes organic farming among farmers",
                "Active",
                "₹50,000 per hectare",
                "Farmers practicing organic farming"
            )
        )
        
        val adapter = SchemesAdapter(schemes) { scheme ->
            handleSchemeClick(scheme)
        }
        
        schemesRecyclerView.layoutManager = LinearLayoutManager(context)
        schemesRecyclerView.adapter = adapter
    }
    
    private fun handleSchemeClick(scheme: Scheme) {
        // Handle scheme item click - show details, apply, etc.
        // You can implement a detail dialog or navigate to detail activity
    }
}