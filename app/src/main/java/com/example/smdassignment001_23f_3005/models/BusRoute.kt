package com.example.smdassignment001_23f_3005.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class BusRoute(
    val id: Int,
    val busName: String,
    val routeDescription: String,
    val departureTime: String,
    val fare: String
) : Parcelable