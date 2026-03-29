package com.example.smdassignment001_23f_3005.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smdassignment001_23f_3005.R
import com.example.smdassignment001_23f_3005.models.BusRoute
import java.util.*

class BusAdapter(
    private var busList: List<BusRoute>,
    private val onItemClick: (BusRoute) -> Unit
) : RecyclerView.Adapter<BusAdapter.BusViewHolder>() {

    private var filteredList: List<BusRoute> = busList

    class BusViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvBusName: TextView = view.findViewById(R.id.tv_bus_name)
        val tvRoute: TextView = view.findViewById(R.id.tv_route)
        val tvFare: TextView = view.findViewById(R.id.tv_fare)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BusViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_bus, parent, false)
        return BusViewHolder(view)
    }

    override fun onBindViewHolder(holder: BusViewHolder, position: Int) {
        val bus = filteredList[position]
        holder.tvBusName.text = bus.busName
        holder.tvRoute.text = bus.routeDescription
        holder.tvFare.text = bus.fare
        holder.itemView.setOnClickListener { onItemClick(bus) }
    }

    override fun getItemCount(): Int = filteredList.size

    fun filter(query: String) {
        filteredList = if (query.isEmpty()) {
            busList
        } else {
            busList.filter {
                it.busName.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT)) ||
                it.routeDescription.lowercase(Locale.ROOT).contains(query.lowercase(Locale.ROOT))
            }
        }
        notifyDataSetChanged()
    }
}