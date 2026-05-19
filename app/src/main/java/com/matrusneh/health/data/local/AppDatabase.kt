package com.matrusneh.health.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.OnConflictStrategy
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKick(entry: KickEntry)

    @Query("SELECT * FROM kick_entries ORDER BY timestamp DESC")
    fun getAllKicks(): Flow<List<KickEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNutrition(entry: NutritionEntry)

    @Query("SELECT * FROM nutrition_entries WHERE date = :date")
    fun getNutritionByDate(date: String): Flow<List<NutritionEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: Reminder)

    @Query("SELECT * FROM reminders ORDER BY dateTime ASC")
    fun getAllReminders(): Flow<List<Reminder>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDangerAlert(alert: DangerAlert)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVitals(vitals: VitalsEntry)

    @Query("SELECT * FROM vitals_entries ORDER BY timestamp DESC")
    fun getAllVitals(): Flow<List<VitalsEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: MedicalReport)

    @Query("SELECT * FROM medical_reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<MedicalReport>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRegisteredMother(mother: RegisteredMother)

    @Query("SELECT * FROM registered_mothers ORDER BY lastUpdate DESC")
    fun getAllRegisteredMothers(): Flow<List<RegisteredMother>>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getUserProfile(): Flow<UserProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUserProfile(profile: UserProfile)

    @Query("DELETE FROM user_profile WHERE id = 1")
    suspend fun deleteUserProfile()
}

@Database(
    entities = [
        KickEntry::class,
        NutritionEntry::class,
        Reminder::class,
        DangerAlert::class,
        UserProfile::class,
        VitalsEntry::class,
        MedicalReport::class,
        RegisteredMother::class
    ],
    version = 3
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun healthDao(): HealthDao
}
