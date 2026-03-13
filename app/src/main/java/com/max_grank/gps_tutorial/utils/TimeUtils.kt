package com.max_grank.gps_tutorial.utils

import android.annotation.SuppressLint
import android.icu.util.Calendar
import androidx.compose.ui.text.intl.Locale
import java.text.SimpleDateFormat

@SuppressLint("SimpleDateFormat")
object TimeUtils {

    val timeFormatter = SimpleDateFormat("HH:mm:ss:SS")

    fun getTimerTime(startTimeMillis: Long): String {
        val elapsedTimeInMillis = System.currentTimeMillis() - startTimeMillis
        val cv = Calendar.getInstance()
        cv.timeInMillis = elapsedTimeInMillis
        return timeFormatter.format(cv.time)
    }
}