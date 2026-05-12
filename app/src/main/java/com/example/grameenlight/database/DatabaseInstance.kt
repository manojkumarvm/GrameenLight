package com.example.grameenlight.database

import android.content.Context
import androidx.room.Room

object DatabaseInstance {
    @Volatile private var DB: AppDatabase? = null

    fun get(context: Context): AppDatabase {
        return DB ?: synchronized(this) {
            Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "gl_db"
            ).build().also { DB = it }
        }
    }
}