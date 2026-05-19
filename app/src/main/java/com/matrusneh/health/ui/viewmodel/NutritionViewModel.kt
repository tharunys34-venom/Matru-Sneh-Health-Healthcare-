package com.matrusneh.health.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.data.local.NutritionEntry
import com.matrusneh.health.data.repository.HealthRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class NutritionViewModel(private val repository: HealthRepository) : ViewModel() {

    private val todayDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    val todayNutrition: StateFlow<List<NutritionEntry>> = repository.getNutritionByDate(todayDate)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleNutrition(foodName: String, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.insertNutrition(
                NutritionEntry(
                    date = todayDate,
                    foodName = foodName,
                    completed = isCompleted
                )
            )
        }
    }
    
    // Initial setup if empty for today
    fun ensureInitialData(foodItems: List<String>) {
        viewModelScope.launch {
            // This is a bit simplified; in real app we'd check if they exist first.
            // But insertNutrition uses REPLACE, so we need to be careful not to overwrite 'true' with 'false'.
        }
    }
}

class NutritionViewModelFactory(private val repository: HealthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NutritionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NutritionViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
