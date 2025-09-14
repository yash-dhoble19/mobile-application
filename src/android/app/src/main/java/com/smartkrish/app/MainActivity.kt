package com.smartkrish.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.smartkrish.app.fragments.HomeFragment
import com.smartkrish.app.fragments.NewsFragment
import com.smartkrish.app.fragments.SchemesFragment
import com.smartkrish.app.dialogs.AIAssistantDialog

class MainActivity : AppCompatActivity() {
    
    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var aiAssistantFab: FloatingActionButton
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        setupViews()
        setupNavigation()
        
        // Load home fragment by default
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }
    
    private fun setupViews() {
        bottomNavigation = findViewById(R.id.bottom_navigation)
        aiAssistantFab = findViewById(R.id.ai_assistant_fab)
        
        // Setup AI Assistant FAB click
        aiAssistantFab.setOnClickListener {
            showAIAssistant()
        }
    }
    
    private fun setupNavigation() {
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_schemes -> {
                    loadFragment(SchemesFragment())
                    true
                }
                R.id.nav_news -> {
                    loadFragment(NewsFragment())
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.commit {
            replace(R.id.fragment_container, fragment)
        }
    }
    
    private fun showAIAssistant() {
        val aiDialog = AIAssistantDialog()
        aiDialog.show(supportFragmentManager, "AIAssistantDialog")
    }
}