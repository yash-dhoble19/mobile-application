package com.smartkrish.app.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.smartkrish.app.R
import com.smartkrish.app.adapters.QuickActionsAdapter
import com.smartkrish.app.adapters.RecentActivitiesAdapter
import com.smartkrish.app.models.QuickAction
import com.smartkrish.app.models.RecentActivity

class HomeFragment : Fragment() {
    
    private lateinit var quickActionsRecyclerView: RecyclerView
    private lateinit var recentActivitiesRecyclerView: RecyclerView
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupQuickActions(view)
        setupRecentActivities(view)
    }
    
    private fun setupQuickActions(view: View) {
        quickActionsRecyclerView = view.findViewById(R.id.quick_actions_recyclerview)
        
        val quickActions = listOf(
            QuickAction("Weather", "Check current weather", R.drawable.ic_weather),
            QuickAction("Schemes", "Government schemes", R.drawable.ic_schemes),
            QuickAction("Market", "Crop prices", R.drawable.ic_market),
            QuickAction("Tips", "Farming tips", R.drawable.ic_tips)
        )
        
        val adapter = QuickActionsAdapter(quickActions) { action ->
            handleQuickActionClick(action)
        }
        
        quickActionsRecyclerView.layoutManager = LinearLayoutManager(
            context, 
            LinearLayoutManager.HORIZONTAL, 
            false
        )
        quickActionsRecyclerView.adapter = adapter
    }
    
    private fun setupRecentActivities(view: View) {
        recentActivitiesRecyclerView = view.findViewById(R.id.recent_activities_recyclerview)
        
        val recentActivities = listOf(
            RecentActivity("Checked weather forecast", "2 hours ago", R.drawable.ic_weather),
            RecentActivity("Applied for PM-KISAN scheme", "1 day ago", R.drawable.ic_schemes),
            RecentActivity("Viewed market prices", "2 days ago", R.drawable.ic_market),
            RecentActivity("Read farming tips", "3 days ago", R.drawable.ic_tips)
        )
        
        val adapter = RecentActivitiesAdapter(recentActivities)
        recentActivitiesRecyclerView.layoutManager = LinearLayoutManager(context)
        recentActivitiesRecyclerView.adapter = adapter
    }
    
    private fun handleQuickActionClick(action: QuickAction) {
        when (action.title) {
            "Weather" -> {
                // Navigate to weather section or show weather info
            }
            "Schemes" -> {
                // Navigate to schemes page
                (activity as? MainActivity)?.let { mainActivity ->
                    mainActivity.findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottom_navigation)
                        .selectedItemId = R.id.nav_schemes
                }
            }
            "Market" -> {
                // Show market prices
            }
            "Tips" -> {
                // Show farming tips
            }
        }
    }
}