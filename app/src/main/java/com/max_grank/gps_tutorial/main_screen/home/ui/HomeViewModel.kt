package com.max_grank.gps_tutorial.main_screen.home.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.max_grank.gps_tutorial.utils.TimeUtils
import com.max_grank.gps_tutorial.utils.TimerManager
import dagger.hilt.android.lifecycle.HiltViewModel
import java.sql.Time
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val timerManager: TimerManager
) : ViewModel() {
    val timerState = mutableStateOf("00:00:00:00")

    fun startTimer(startTimeInMillis: Long) {
        timerManager.startTimer(object : TimerTask() {
            override fun run() {
                timerState.value = TimeUtils.getTimerTime(startTimeInMillis)
            }
        })
    }

    fun stopTimer() {
        timerManager.stopTimer()
    }
}