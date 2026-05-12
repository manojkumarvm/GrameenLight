package com.example.grameenlight.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.grameenlight.model.PoleReport

@Database(entities = [PoleReport::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): PoleReportDao
}