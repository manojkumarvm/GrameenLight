package com.example.grameenlight.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.grameenlight.database.DatabaseInstance
import com.example.grameenlight.model.PoleReport
import com.example.grameenlight.model.PoleStatus
import com.example.grameenlight.repository.PoleRepository
import kotlinx.coroutines.launch

class PoleViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = PoleRepository(DatabaseInstance.get(app).dao())
    val allReports = repo.getAll()

    fun submitReport(poleId: String, status: PoleStatus): String {
        val id = "GL-${(10000..99999).random()}"
        val report = PoleReport(
            complaintId = id,
            poleId = poleId,
            status = status.name
        )
        viewModelScope.launch {
            repo.save(report)
        }
        return id
    }
}