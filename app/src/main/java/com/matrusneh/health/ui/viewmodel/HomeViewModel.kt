package com.matrusneh.health.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matrusneh.health.data.local.UserProfile
import com.matrusneh.health.data.repository.HealthRepository
import com.matrusneh.health.data.local.MedicalReport
import com.matrusneh.health.data.local.RegisteredMother
import com.matrusneh.health.data.local.VitalsEntry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.*

class HomeViewModel(private val repository: HealthRepository) : ViewModel() {

    val userProfile: StateFlow<UserProfile?> = repository.getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val registeredMothers: StateFlow<List<RegisteredMother>> = repository.getAllRegisteredMothers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allVitals: StateFlow<List<VitalsEntry>> = repository.getAllVitals()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allReports: StateFlow<List<MedicalReport>> = repository.getAllReports()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun logVitals(weight: Float, sys: Int, dia: Int) {
        viewModelScope.launch {
            repository.insertVitals(VitalsEntry(timestamp = System.currentTimeMillis(), weight = weight, sysBp = sys, diaBp = dia, pulse = null, notes = null))
        }
    }

    fun switchRole() {
        viewModelScope.launch {
            val current = userProfile.value ?: return@launch
            val newRole = if (current.role == "PATIENT") "DOCTOR" else "PATIENT"
            repository.saveUserProfile(current.copy(role = newRole))
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    fun calculatePregnancyWeek(startDate: Long): Int {
        val diff = System.currentTimeMillis() - (startDate)
        val weeks = diff / (7L * 24 * 60 * 60 * 1000)
        return weeks.toInt().coerceAtLeast(1)
    }

    fun getBabyGrowthUpdate(week: Int): String {
        return when (week) {
            in 1..4 -> "Your baby is tiny like a poppy seed."
            in 5..8 -> "Your baby is the size of a raspberry."
            in 9..12 -> "Your baby is the size of a lime."
            in 13..16 -> "Your baby is the size of an avocado."
            in 17..20 -> "Your baby is the size of a banana."
            in 21..24 -> "Your baby is the size of a corn."
            in 25..28 -> "Your baby is the size of an eggplant."
            in 29..32 -> "Your baby is the size of a squash."
            in 33..36 -> "Your baby is the size of a pineapple."
            else -> "Your baby is almost ready to meet you!"
        }
    }
}

class HomeViewModelFactory(private val repository: HealthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
