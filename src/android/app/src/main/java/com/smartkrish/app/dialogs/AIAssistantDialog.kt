package com.smartkrish.app.dialogs

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.google.android.material.button.MaterialButton
import com.smartkrish.app.R

class AIAssistantDialog : DialogFragment() {
    
    private lateinit var micButton: MaterialButton
    private lateinit var cameraButton: ImageButton
    private lateinit var messageButton: ImageButton
    private lateinit var muteButton: ImageButton
    private lateinit var endCallButton: MaterialButton
    private lateinit var statusText: TextView
    
    private var isListening = false
    private var isMuted = false
    
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        
        // Make dialog full screen with black background
        dialog.window?.let { window ->
            window.setLayout(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            window.statusBarColor = android.graphics.Color.BLACK
            window.navigationBarColor = android.graphics.Color.BLACK
        }
        
        return dialog
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_ai_assistant, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViews(view)
        setupClickListeners()
    }
    
    private fun setupViews(view: View) {
        micButton = view.findViewById(R.id.mic_button)
        cameraButton = view.findViewById(R.id.camera_button)
        messageButton = view.findViewById(R.id.message_button)
        muteButton = view.findViewById(R.id.mute_button)
        endCallButton = view.findViewById(R.id.end_call_button)
        statusText = view.findViewById(R.id.status_text)
        
        // Set initial status
        statusText.text = "Hi! I'm Smart Krish AI. How can I help you today?"
    }
    
    private fun setupClickListeners() {
        micButton.setOnClickListener {
            toggleListening()
        }
        
        cameraButton.setOnClickListener {
            handleCameraClick()
        }
        
        messageButton.setOnClickListener {
            handleMessageClick()
        }
        
        muteButton.setOnClickListener {
            toggleMute()
        }
        
        endCallButton.setOnClickListener {
            dismiss()
        }
    }
    
    private fun toggleListening() {
        isListening = !isListening
        
        if (isListening) {
            micButton.setIconResource(R.drawable.ic_mic_off)
            micButton.text = "Stop Listening"
            statusText.text = "I'm listening... Ask me anything about farming!"
            startListening()
        } else {
            micButton.setIconResource(R.drawable.ic_mic)
            micButton.text = "Start Listening"
            statusText.text = "Tap the microphone to start speaking"
            stopListening()
        }
    }
    
    private fun toggleMute() {
        isMuted = !isMuted
        
        if (isMuted) {
            muteButton.setImageResource(R.drawable.ic_volume_off)
            statusText.text = "Audio muted"
        } else {
            muteButton.setImageResource(R.drawable.ic_volume_up)
            statusText.text = "Audio enabled"
        }
    }
    
    private fun handleCameraClick() {
        statusText.text = "Camera feature coming soon..."
        // Implement camera functionality for visual recognition
    }
    
    private fun handleMessageClick() {
        statusText.text = "Text chat feature coming soon..."
        // Implement text chat functionality
    }
    
    private fun startListening() {
        // Implement speech recognition
        // For now, simulate AI response after a delay
        view?.postDelayed({
            if (isListening) {
                simulateAIResponse()
            }
        }, 3000)
    }
    
    private fun stopListening() {
        // Stop speech recognition
    }
    
    private fun simulateAIResponse() {
        val responses = listOf(
            "Based on the current weather, it's a good time for watering your crops.",
            "The monsoon forecast looks promising for this season.",
            "Consider applying for the PM-KISAN scheme if you haven't already.",
            "Your local market prices for wheat have increased by 5% this week.",
            "I recommend checking the soil moisture levels before next irrigation."
        )
        
        val randomResponse = responses.random()
        statusText.text = randomResponse
        
        // Reset listening state
        isListening = false
        micButton.setIconResource(R.drawable.ic_mic)
        micButton.text = "Start Listening"
    }
}