package com.max_grank.gps_tutorial.main_screen.bottom_nav_bar.data

import com.max_grank.gps_tutorial.R

sealed class BottomMenuItem(
    val title: String,
    val iconId: Int
) {
    data object Home: BottomMenuItem("Home", R.drawable.round_home_24)
    data object Track: BottomMenuItem("Track", R.drawable.ic_tracks)
    data object Settings: BottomMenuItem("Settings", R.drawable.outline_settings_24)
}