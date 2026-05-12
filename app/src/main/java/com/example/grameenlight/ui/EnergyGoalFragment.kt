package com.example.grameenlight.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.grameenlight.R
import com.example.grameenlight.model.PoleStatus
import com.example.grameenlight.viewmodel.PoleViewModel
import com.google.android.material.switchmaterial.SwitchMaterial

class EnergyGoalFragment : Fragment() {

    private val viewModel: PoleViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_energy_goal, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tvSaved = view.findViewById<TextView>(R.id.tv_energy_saved)
        val progress = view.findViewById<ProgressBar>(R.id.progress_energy)
        val tvCount = view.findViewById<TextView>(R.id.tv_report_count)
        val themeSwitch = view.findViewById<SwitchMaterial>(R.id.switch_theme)

        viewModel.allReports.observe(viewLifecycleOwner) { reports ->
            val dayReports = reports.count { it.status == PoleStatus.BURNING_IN_DAY.name }
            val saved = dayReports * 5
            tvSaved.text = "$saved kWh"
            progress.progress = minOf(saved, 100)
            tvCount.text = "Daytime burning reports: $dayReports"
        }

        themeSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked)
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            else
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}