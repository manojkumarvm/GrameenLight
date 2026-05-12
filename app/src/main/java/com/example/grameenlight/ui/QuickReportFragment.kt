package com.example.grameenlight.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.grameenlight.R
import com.example.grameenlight.model.PoleData
import com.example.grameenlight.model.PoleStatus
import com.example.grameenlight.viewmodel.PoleViewModel

class QuickReportFragment : Fragment() {

    private val viewModel: PoleViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_quick_report, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val spinner = view.findViewById<Spinner>(R.id.spinner_pole)
        val tvResult = view.findViewById<TextView>(R.id.tv_complaint_id)

        // Load pole IDs into spinner
        val poleIds = PoleData.poles.map { it.poleId }
        spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            poleIds
        )

        fun report(status: PoleStatus) {
            val pole = spinner.selectedItem.toString()
            val complaintId = viewModel.submitReport(pole, status)
            tvResult.text = "✅ Complaint Submitted!\n\nID: $complaintId\nPole: $pole\nStatus: ${status.name}"
        }

        view.findViewById<Button>(R.id.btn_working).setOnClickListener {
            report(PoleStatus.WORKING)
        }
        view.findViewById<Button>(R.id.btn_fused).setOnClickListener {
            report(PoleStatus.FUSED)
        }
        view.findViewById<Button>(R.id.btn_burning_day).setOnClickListener {
            report(PoleStatus.BURNING_IN_DAY)
        }
    }
}