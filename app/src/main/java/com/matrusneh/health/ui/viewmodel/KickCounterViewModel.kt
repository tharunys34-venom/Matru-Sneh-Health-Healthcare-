package com.matrusneh.health.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.data.local.KickEntry
import com.matrusneh.health.data.repository.HealthRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KickCounterViewModel(private val repository: HealthRepository) : ViewModel() {

    val allKicks: StateFlow<List<KickEntry>> = repository.getAllKicks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addKick() {
        viewModelScope.launch {
            val entry = KickEntry(
                timestamp = System.currentTimeMillis(),
                count = 1
            )
            repository.insertKick(entry)
        }
    }
}

class KickCounterViewModelFactory(private val repository: HealthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KickCounterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return KickCounterViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
