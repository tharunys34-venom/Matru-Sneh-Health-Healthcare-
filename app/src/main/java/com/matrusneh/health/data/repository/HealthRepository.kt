package com.matrusneh.health.data.repository

import com.matrusneh.health.data.local.HealthDao
import com.matrusneh.health.data.local.KickEntry
import com.matrusneh.health.data.local.NutritionEntry
import com.matrusneh.health.data.local.Reminder
import com.matrusneh.health.data.local.DangerAlert
import com.matrusneh.health.data.local.UserProfile
import com.matrusneh.health.data.local.RegisteredMother
import com.matrusneh.health.data.local.VitalsEntry
import com.matrusneh.health.data.local.MedicalReport
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.first

import androidx.work.*
import com.matrusneh.health.worker.ReminderWorker
import java.util.concurrent.TimeUnit

class HealthRepository(private val dao: HealthDao, private val context: android.content.Context) {
    fun getAllKicks(): Flow<List<KickEntry>> = dao.getAllKicks()
    suspend fun insertKick(entry: KickEntry) = dao.insertKick(entry)

    fun getNutritionByDate(date: String): Flow<List<NutritionEntry>> = dao.getNutritionByDate(date)
    suspend fun insertNutrition(entry: NutritionEntry) = dao.insertNutrition(entry)

    fun getAllReminders(): Flow<List<Reminder>> = dao.getAllReminders()
    suspend fun insertReminder(reminder: Reminder) = dao.insertReminder(reminder)

    suspend fun insertDangerAlert(alert: DangerAlert) = dao.insertDangerAlert(alert)

    fun getUserProfile(): Flow<UserProfile?> = dao.getUserProfile()
    suspend fun saveUserProfile(profile: UserProfile) {
        dao.saveUserProfile(profile)
        
        // If a new Mother (Patient) registers, automatically add her to the Doctor's list
        if (profile.role == "PATIENT") {
            val week = calculatePregnancyWeek(profile.pregnancyStartDate ?: System.currentTimeMillis())
            val registeredMother = RegisteredMother(
                id = "p_${System.currentTimeMillis()}", // Unique ID for this registration
                name = profile.name,
                week = week,
                status = "Normal",
                lastUpdate = System.currentTimeMillis()
            )
            dao.insertRegisteredMother(registeredMother)
        }
        
        seedSampleData()
    }

    private fun calculatePregnancyWeek(startDate: Long): Int {
        val diff = System.currentTimeMillis() - startDate
        val weeks = diff / (7L * 24 * 60 * 60 * 1000)
        return weeks.toInt().coerceAtLeast(1)
    }

    suspend fun logout() {
        dao.deleteUserProfile()
    }

    fun getAllVitals(): Flow<List<VitalsEntry>> = dao.getAllVitals()
    suspend fun insertVitals(vitals: VitalsEntry) = dao.insertVitals(vitals)

    fun getAllReports(): Flow<List<MedicalReport>> = dao.getAllReports()
    suspend fun insertReport(report: MedicalReport) = dao.insertReport(report)

    fun getAllRegisteredMothers(): Flow<List<RegisteredMother>> = dao.getAllRegisteredMothers()
    suspend fun insertRegisteredMother(mother: RegisteredMother) = dao.insertRegisteredMother(mother)

    suspend fun seedSampleData() {
        val profile = dao.getUserProfile().firstOrNull() ?: return
        
        if (profile.role == "PATIENT") {
            val now = System.currentTimeMillis()
            val dayMillis = 86400000L

            // Seed a history of Kicks (last 3 days)
            if (dao.getAllKicks().first().isEmpty()) {
                dao.insertKick(KickEntry(timestamp = now - dayMillis, count = 12))
                dao.insertKick(KickEntry(timestamp = now - (dayMillis * 2), count = 10))
                dao.insertKick(KickEntry(timestamp = now - (dayMillis * 3), count = 14))
            }

            // Seed a history of Vitals (Tracking weight gain and BP stability)
            if (dao.getAllVitals().first().isEmpty()) {
                dao.insertVitals(VitalsEntry(timestamp = now - (dayMillis * 7), weight = 64.0f, sysBp = 118, diaBp = 78, pulse = 70, notes = "Week 20 check"))
                dao.insertVitals(VitalsEntry(timestamp = now - (dayMillis * 14), weight = 63.2f, sysBp = 120, diaBp = 80, pulse = 72, notes = "Initial 2nd tri vitals"))
                dao.insertVitals(VitalsEntry(timestamp = now, weight = 65.5f, sysBp = 122, diaBp = 82, pulse = 74, notes = "Today's check"))
            }

            // Seed a variety of Medical Reports
            if (dao.getAllReports().first().isEmpty()) {
                // Ultrasound Report
                dao.insertReport(MedicalReport(
                    title = "20-Week Anomaly Scan", 
                    timestamp = now - (dayMillis * 10), 
                    fileUri = "sample_uri_1", 
                    category = "Ultrasound", 
                    doctorNotes = "Fetal anatomy appears normal. Heart rate is 145 bpm. Placenta is posterior."
                ))
                // Blood Test Report
                dao.insertReport(MedicalReport(
                    title = "Glucose Tolerance Test", 
                    timestamp = now - (dayMillis * 5), 
                    fileUri = "sample_uri_2", 
                    category = "Blood Test", 
                    doctorNotes = "Normal results. No signs of gestational diabetes."
                ))
                // Prescription/Note
                dao.insertReport(MedicalReport(
                    title = "Doctor's Consultation Note", 
                    timestamp = now - (dayMillis * 2), 
                    fileUri = "sample_uri_3", 
                    category = "Consultation", 
                    doctorNotes = "Continue with Iron and Calcium supplements. Increase water intake."
                ))
            }

            // Seed Nutrition Logs for today
            val todayStr = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            if (dao.getNutritionByDate(todayStr).first().isEmpty()) {
                dao.insertNutrition(NutritionEntry(date = todayStr, foodName = "Folic Acid Tablet", completed = true))
                dao.insertNutrition(NutritionEntry(date = todayStr, foodName = "Iron Supplement", completed = false))
                dao.insertNutrition(NutritionEntry(date = todayStr, foodName = "Protein Rich Breakfast", completed = true))
            }

        } else if (profile.role == "DOCTOR") {
            val now = System.currentTimeMillis()
            val dayMillis = 86400000L
            // Seed multiple registered mothers for the doctor to monitor
            if (dao.getAllRegisteredMothers().first().isEmpty()) {
                dao.insertRegisteredMother(RegisteredMother("m1", "Lakshmi Devi", 24, "Normal", now - dayMillis))
                dao.insertRegisteredMother(RegisteredMother("m2", "Savitha R.", 32, "Critical", now - (dayMillis / 2)))
                dao.insertRegisteredMother(RegisteredMother("m3", "Priya Mani", 18, "Warning", now - (dayMillis * 2)))
            }

            // Seed multiple danger alerts to show the doctor's priority list
            dao.insertDangerAlert(DangerAlert(symptom = "Severe Abdominal Pain", severity = "Critical", timestamp = System.currentTimeMillis() - 3600000))
            dao.insertDangerAlert(DangerAlert(symptom = "Swelling in Feet", severity = "Medium", timestamp = System.currentTimeMillis() - 7200000))
        }
    }

    fun scheduleDailyReminder() {
        val workRequest = PeriodicWorkRequestBuilder<ReminderWorker>(24, TimeUnit.HOURS)
            .setInputData(workDataOf(
                "title" to "Daily Nutrition Check",
                "message" to "Don't forget to track your nutrition today!"
            ))
            .build()
        
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "daily_reminder",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}
