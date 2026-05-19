package com.matrusneh.health

import android.app.Application
import androidx.room.Room
import com.matrusneh.health.data.local.AppDatabase
import com.matrusneh.health.data.repository.HealthRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MatruSnehApp : Application() {
    private val database by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "matru_sneh_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    val repository by lazy {
        HealthRepository(database.healthDao(), this)
    }

    override fun onCreate() {
        super.onCreate()
        repository.scheduleDailyReminder()
        
        // Seed sample data in a background coroutine
        @Suppress("OPT_IN_USAGE")
        GlobalScope.launch {
            repository.seedSampleData()
        }
    }
}
