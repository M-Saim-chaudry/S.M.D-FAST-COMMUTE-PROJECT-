package com.example.smdassignment001_23f_3005.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smdassignment001_23f_3005.R
import com.example.smdassignment001_23f_3005.adapters.BusAdapter
import com.example.smdassignment001_23f_3005.models.BusRoute

class DashboardFragment : Fragment() {

    private lateinit var adapter: BusAdapter
    private val busList = listOf(
        BusRoute(1, "Sargodha Express", "Sargodha to Lahore", "08:00 AM", "Rs. 1200"),
        BusRoute(2, "CFD Shuttle", "Faisalabad to FAST", "07:30 AM", "Rs. 200"),
        BusRoute(3, "Islamabad Metro", "Pindi to Islamabad", "09:00 AM", "Rs. 50"),
        BusRoute(4, "City Link", "Main Gate to Library", "10:00 AM", "Free"),
        BusRoute(5, "Coastal Cruiser", "Karachi to Gawadar", "11:00 PM", "Rs. 2500")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        // Find and set student name from intent extra
        val userName = activity?.intent?.getStringExtra("USER_NAME") ?: "Student"
        view.findViewById<TextView>(R.id.txt_name)?.text = userName

        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_bus_list)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        adapter = BusAdapter(busList) { bus ->
            val fragment = BusDetailFragment.newInstance(bus)
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter

        val etSearch = view.findViewById<EditText>(R.id.et_search)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        return view
    }
}