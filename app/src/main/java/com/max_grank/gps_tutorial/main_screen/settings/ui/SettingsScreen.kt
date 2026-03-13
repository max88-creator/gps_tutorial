package com.max_grank.gps_tutorial.main_screen.settings.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.gps_tutorial.custom_ui.CustomDropDownMenu
import com.max_grank.gps_tutorial.main_screen.settings.data.ColorPickerData

@Composable
fun SettingsScreen() {
    val optionsUpdateTime = listOf("3000", "5000", "10000")
    val optionPriority = listOf("Low", "Medium", "High")
    val optionTrackLineWidth = listOf("5", "10", "15")
    val optionTrackLineColor = listOf(
        ColorPickerData(color = Color.Red),
        ColorPickerData(color = Color.Blue),
        ColorPickerData(color = Color.Green),
        ColorPickerData(color = Color.Yellow),
        ColorPickerData(color = Color.Cyan),
        ColorPickerData(color = Color.Black),
        ColorPickerData(color = Color.Magenta)
    )

    val selectedUpdateTime = remember { mutableStateOf(optionsUpdateTime[0]) }

    val selectedOptionsPriority = remember { mutableStateOf(optionPriority[0]) }

    val selectedTrackLineWidth = remember { mutableStateOf(optionTrackLineWidth[0]) }

    val colorListState = remember { mutableStateOf(optionTrackLineColor) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Location update time",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )
        CustomDropDownMenu(
            options = optionsUpdateTime,
            selectedOption = selectedUpdateTime.value
        ) { selectedOption ->
            selectedUpdateTime.value = selectedOption
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Priority",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )
        CustomDropDownMenu(
            options = optionPriority,
            selectedOption = selectedOptionsPriority.value
        ) { selectedOption ->
            selectedOptionsPriority.value = selectedOption
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Track line width",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )
        CustomDropDownMenu(
            options = optionTrackLineWidth,
            selectedOption = selectedTrackLineWidth.value
        ) { selectedOption ->
            selectedTrackLineWidth.value = selectedOption
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Track line color",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color.Black
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(colorListState.value) { colorPickerData ->
                ColorPickerItem(colorPickerData) {
                    colorListState.value = colorListState.value.map {cpd ->
                        cpd.copy(
                            isChecked = cpd.color == colorPickerData.color
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
            }
        }
    }
}