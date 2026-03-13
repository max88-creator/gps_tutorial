package com.max_grank.gps_tutorial.main_screen.track.ui

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TrackScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)

    ) {
       items(15) {
           TrackItemUi()
           Spacer(modifier = Modifier.height(5.dp))
       }
    }
}