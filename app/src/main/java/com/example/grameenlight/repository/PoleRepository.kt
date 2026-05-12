package com.example.grameenlight.repository

import com.example.grameenlight.database.PoleReportDao
import com.example.grameenlight.model.PoleReport
import com.google.firebase.firestore.FirebaseFirestore

class PoleRepository(private val dao: PoleReportDao) {

    private val firestore = FirebaseFirestore.getInstance()

    suspend fun save(report: PoleReport) {
        // Save locally
        dao.insert(report)
        // Save to Firebase
        firestore.collection("reports")
            .document(report.complaintId)
            .set(mapOf(
                "complaintId" to report.complaintId,
                "poleId" to report.poleId,
                "status" to report.status,
                "repairStatus" to report.repairStatus,
                "reportedAt" to report.reportedAt
            ))
    }

    fun getAll() = dao.getAll()
}