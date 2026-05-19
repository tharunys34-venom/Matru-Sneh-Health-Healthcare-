package com.matrusneh.health.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.data.local.DangerAlert
import com.matrusneh.health.data.repository.HealthRepository
import kotlinx.coroutines.launch

class DangerViewModel(private val repository: HealthRepository) : ViewModel() {

    fun reportDangerSign(symptom: String, severity: String) {
        viewModelScope.launch {
            repository.insertDangerAlert(
                DangerAlert(
                    symptom = symptom,
                    severity = severity,
                    timestamp = System.currentTimeMillis()
                )
            )
        }
    }
}

class DangerViewModelFactory(private val repository: HealthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DangerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DangerViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
