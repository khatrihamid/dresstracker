package com.hamid.satindress

import android.app.Application
import androidx.room.Room
import com.hamid.satindress.data.AppDatabase

class App : Application() {
    companion object {
        lateinit var database: AppDatabase
    }

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "satindress_db"
        )
        .fallbackToDestructiveMigration()
        .build()
    }
}
