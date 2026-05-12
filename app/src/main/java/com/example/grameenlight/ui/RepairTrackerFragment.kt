package com.example.grameenlight.ui

import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.grameenlight.R
import com.example.grameenlight.model.PoleReport
import com.example.grameenlight.viewmodel.PoleViewModel

class RepairTrackerFragment : Fragment() {

    private val viewModel: PoleViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_repair_tracker, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recycler = view.findViewById<RecyclerView>(R.id.recycler_complaints)
        recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel.allReports.observe(viewLifecycleOwner) { reports ->
            recycler.adapter = ComplaintAdapter(reports)
        }
    }
}

class ComplaintAdapter(private val list: List<PoleReport>) :
    RecyclerView.Adapter<ComplaintAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val id: TextView = v.findViewById(R.id.tv_complaint_id_item)
        val pole: TextView = v.findViewById(R.id.tv_pole_id)
        val status: TextView = v.findViewById(R.id.tv_status)
        val repair: TextView = v.findViewById(R.id.tv_repair_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_complaint, parent, false))

    override fun getItemCount() = list.size

    override fun onBindViewHolder(h: VH, i: Int) {
        val r = list[i]
        h.id.text = "ID: ${r.complaintId}"
        h.pole.text = "Pole: ${r.poleId}"
        h.status.text = "Issue: ${r.status}"
        h.repair.text = "Repair: ${r.repairStatus}"
        h.repair.setTextColor(when (r.repairStatus) {
            "Fixed"    -> 0xFF4CAF50.toInt()
            "Assigned" -> 0xFFFF9800.toInt()
            else       -> 0xFFF44336.toInt()
        })
    }
}