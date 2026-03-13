package com.max_grank.gps_tutorial.main_screen.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.max_grank.gps_tutorial.R
import com.max_grank.gps_tutorial.custom_ui.RoundedCornerText
import com.max_grank.gps_tutorial.main_screen.home.map_utils.initMyLocationOverlay
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {

    val context = LocalContext.current

    val mapView = remember {
        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(10.0)
        }
    }

    var myLocationNewOverlay by remember {
        mutableStateOf<MyLocationNewOverlay?>(null)
    }

    LaunchedEffect(Unit) {
        myLocationNewOverlay = initMyLocationOverlay(mapView)
        mapView.overlays.add(myLocationNewOverlay)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        AndroidView(
            factory = {
                mapView
            },
            modifier = Modifier
                .fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                RoundedCornerText(text = "Time: ${viewModel.timerState.value}")
                Spacer(modifier = Modifier.height(3.dp))
                RoundedCornerText(text = "Average speed: 0.0 km/h")
                Spacer(modifier = Modifier.height(3.dp))
                RoundedCornerText(text = "Speed: 0.0 km/h")
                Spacer(modifier = Modifier.height(3.dp))
                RoundedCornerText(
                    text = "Distance: 0.0 km/h",
                    fontSize = 22,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                FloatingActionButton(
                    onClick = {
                        myLocationNewOverlay?.enableFollowLocation()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_my_location_24),
                        contentDescription = "Location"
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
                FloatingActionButton(
                    onClick = {
                        mapView.controller.animateTo(myLocationNewOverlay?.myLocation)
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_location_pin_24),
                        contentDescription = "MyLocation"
                    )
                }
                Spacer(modifier = Modifier.height(5.dp))
                FloatingActionButton(
                    onClick = {
                        viewModel.startTimer(System.currentTimeMillis())
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_play_move),
                        contentDescription = "Start"
                    )
                }
            }
        }
    }
}