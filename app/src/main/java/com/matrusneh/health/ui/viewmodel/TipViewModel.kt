package com.matrusneh.health.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TipViewModel : ViewModel() {
    private val _currentTip = MutableStateFlow("Loading smart tip...")
    val currentTip: StateFlow<String> = _currentTip

    fun generateTip(week: Int) {
        // Simulating AI generation based on week
        val tips = listOf(
            "Based on your current week ($week), increasing folic acid is highly recommended.",
            "AI Suggestion: You might feel more tired this week. Try short 10-minute walks.",
            "Nutrition AI: Adding more Ragi to your breakfast can help maintain iron levels.",
            "Smart Reminder: It's almost time for your 2nd trimester scan. Keep your reports ready."
        )
        _currentTip.value = tips.random()
    }
}
