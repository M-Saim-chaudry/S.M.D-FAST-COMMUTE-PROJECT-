package com.example.smdassignment001_23f_3005.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.smdassignment001_23f_3005.R
import com.example.smdassignment001_23f_3005.models.BusRoute

class BusDetailFragment : Fragment() {

    companion object {
        private const val ARG_BUS_ROUTE = "bus_route"

        fun newInstance(busRoute: BusRoute): BusDetailFragment {
            val fragment = BusDetailFragment()
            val args = Bundle()
            args.putParcelable(ARG_BUS_ROUTE, busRoute)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_bus_detail, container, false)

        val busRoute = arguments?.getParcelable<BusRoute>(ARG_BUS_ROUTE)

        busRoute?.let {
            view.findViewById<TextView>(R.id.tv_bus_name).text = it.busName
            view.findViewById<TextView>(R.id.tv_route_desc).text = "Route: ${it.routeDescription}"
            view.findViewById<TextView>(R.id.tv_departure).text = "Departure: ${it.departureTime}"
            view.findViewById<TextView>(R.id.tv_fare).text = "Fare: ${it.fare}"
        }

        view.findViewById<Button>(R.id.btn_back).setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        return view
    }
}