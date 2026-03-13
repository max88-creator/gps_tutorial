package com.max_grank.gps_tutorial

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.max_grank.gps_tutorial.main_screen.bottom_nav_bar.data.BottomMenuItem
import com.max_grank.gps_tutorial.main_screen.bottom_nav_bar.ui.BottomMenu
import com.max_grank.gps_tutorial.main_screen.home.data.HomeNavData
import com.max_grank.gps_tutorial.main_screen.home.ui.HomeScreen
import com.max_grank.gps_tutorial.main_screen.settings.data.SettingsNavData
import com.max_grank.gps_tutorial.main_screen.settings.ui.SettingsScreen
import com.max_grank.gps_tutorial.main_screen.track.data.TrackNavData
import com.max_grank.gps_tutorial.main_screen.track.ui.TrackScreen
import com.max_grank.gps_tutorial.main_screen.track_viewer.data.TrackViewerNavData
import com.max_grank.gps_tutorial.main_screen.track_viewer.ui.TrackerViewerScreen
import com.max_grank.gps_tutorial.ui.theme.Gps_tutorialTheme
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
       setUpOSM(this)
        setContent {
            val navController = rememberNavController()
            val selectedItemState = remember { mutableStateOf(BottomMenuItem.Home.title) }
            Gps_tutorialTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomMenu(
                            selectedItemState.value
                        ) { selectedItemTitle ->
                            selectedItemState.value = selectedItemTitle
                            when (selectedItemTitle) {
                                BottomMenuItem.Home.title ->
                                    navController.navigate(HomeNavData)
                                BottomMenuItem.Track.title ->
                                    navController.navigate(TrackNavData)
                                BottomMenuItem.Settings.title ->
                                    navController.navigate(SettingsNavData)
                            }
                        }
                    }) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = HomeNavData,
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        composable<HomeNavData> {
                            HomeScreen()
                        }
                        composable<TrackNavData> {
                            TrackScreen()
                        }
                        composable<SettingsNavData> {
                            SettingsScreen()
                        }
                        composable<TrackViewerNavData> {
                            TrackerViewerScreen()
                        }
                    }
                }
            }
        }
    }
}

private fun setUpOSM(context: Context) {
    val config = Configuration.getInstance()
    config.load(context, context.getSharedPreferences(
        "osmdroid", Context.MODE_PRIVATE))
    config.userAgentValue = context.packageName
}