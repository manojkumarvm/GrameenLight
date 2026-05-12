package com.example.grameenlight.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class PoleStatus {
    WORKING, FUSED, BURNING_IN_DAY, UNKNOWN
}

@Entity(tableName = "pole_reports")
data class PoleReport(
    @PrimaryKey val complaintId: String,
    val poleId: String,
    val status: String,
    val reportedAt: Long = System.currentTimeMillis(),
    val repairStatus: String = "Pending"
)