package com.matrusneh.health.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kick_entries")
data class KickEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val count: Int
)

@Entity(tableName = "nutrition_entries")
data class NutritionEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String,
    val foodName: String,
    val completed: Boolean
)

@Entity(tableName = "reminders")
data class Reminder(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val dateTime: Long,
    val type: String
)

@Entity(tableName = "danger_alerts")
data class DangerAlert(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val symptom: String,
    val severity: String,
    val timestamp: Long
)

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val role: String, // "PATIENT" or "DOCTOR"
    val pregnancyStartDate: Long? = null,
    val edd: Long? = null,
    val preferredLanguage: String,
    val doctorId: String? = null // For patients to link to a doctor
)

@Entity(tableName = "vitals_entries")
data class VitalsEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val weight: Float?,
    val sysBp: Int?,
    val diaBp: Int?,
    val pulse: Int?,
    val notes: String?
)

@Entity(tableName = "registered_mothers")
data class RegisteredMother(
    @PrimaryKey val id: String,
    val name: String,
    val week: Int,
    val status: String, // "Normal", "Critical", "Warning"
    val lastUpdate: Long
)

@Entity(tableName = "medical_reports")
data class MedicalReport(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val patientId: String = "me", // Link to a patient or "me" for the local user
    val title: String,
    val timestamp: Long,
    val fileUri: String,
    val category: String,
    val doctorNotes: String? = null
)
