package com.max_grank.gps_tutorial.main_screen.home.map_utils

import androidx.core.graphics.drawable.toBitmap
import com.max_grank.gps_tutorial.R
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

fun initMyLocationOverlay(mapView: MapView): MyLocationNewOverlay {
    val gpsProvider = GpsMyLocationProvider(mapView.context)
    val myLocationOverlay = MyLocationNewOverlay(gpsProvider, mapView)
    val personBitmap = mapView.context.getDrawable(R.drawable.ic_my_location_24)
        ?.toBitmap()
    val directionBitmap = mapView.context.getDrawable(R.drawable.ic_play_move)
        ?.toBitmap()
    myLocationOverlay.setPersonIcon(personBitmap)
    myLocationOverlay.setDirectionIcon(directionBitmap)
    myLocationOverlay.enableMyLocation()
    myLocationOverlay.enableFollowLocation()
    return myLocationOverlay
}