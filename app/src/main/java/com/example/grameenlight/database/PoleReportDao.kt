package com.example.grameenlight.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.grameenlight.model.PoleReport

@Dao
interface PoleReportDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(report: PoleReport)

    @Query("SELECT * FROM pole_reports ORDER BY reportedAt DESC")
    fun getAll(): LiveData<List<PoleReport>>
}