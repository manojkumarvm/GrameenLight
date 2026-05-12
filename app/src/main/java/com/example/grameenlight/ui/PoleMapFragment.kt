package com.example.grameenlight.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.grameenlight.R
import com.example.grameenlight.model.PoleData
import com.example.grameenlight.model.PoleStatus
import com.example.grameenlight.viewmodel.PoleViewModel

class PoleMapFragment : Fragment() {

    private val viewModel: PoleViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_pole_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val container = view.findViewById<LinearLayout>(R.id.poles_container)
        val statusMap = mutableMapOf<String, String>()

        viewModel.allReports.observe(viewLifecycleOwner) { reports ->
            statusMap.clear()
            // Keep only latest report per pole
            reports.forEach { if (!statusMap.containsKey(it.poleId)) statusMap[it.poleId] = it.status }
            drawPoles(container, statusMap)
        }
    }

    private fun drawPoles(container: LinearLayout, statusMap: Map<String, String>) {
        container.removeAllViews()

        PoleData.poles.forEach { pole ->
            val status = statusMap[pole.poleId] ?: "UNKNOWN"

            val row = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(24, 24, 24, 24)
                setBackgroundColor(0xFFF9F9F9.toInt())
                val lp = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                lp.setMargins(0, 0, 0, 8)
                layoutParams = lp
            }

            // Color dot
            val dot = View(requireContext()).apply {
                val dotDrawable = when (status) {
                    PoleStatus.WORKING.name -> R.drawable.circle_green
                    PoleStatus.FUSED.name -> R.drawable.circle_red
                    PoleStatus.BURNING_IN_DAY.name -> R.drawable.circle_yellow
                    else -> R.drawable.circle_gray
                }
                setBackgroundResource(dotDrawable)
                layoutParams = LinearLayout.LayoutParams(40, 40).apply {
                    setMargins(0, 0, 24, 0)
                    gravity = android.view.Gravity.CENTER_VERTICAL
                }
            }

            val label = TextView(requireContext()).apply {
                text = "${pole.poleId}   |   Status: $status"
                textSize = 15f
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { gravity = android.view.Gravity.CENTER_VERTICAL }
            }

            row.addView(dot)
            row.addView(label)

            row.setOnClickListener {
                findNavController().navigate(R.id.quickReportFragment)
            }

            container.addView(row)
        }
    }
}