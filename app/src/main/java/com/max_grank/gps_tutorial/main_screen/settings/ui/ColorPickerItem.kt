package com.max_grank.gps_tutorial.main_screen.settings.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.max_grank.gps_tutorial.R
import com.max_grank.gps_tutorial.main_screen.settings.data.ColorPickerData


@Composable
fun ColorPickerItem(
    colorPickerData: ColorPickerData,
    onColorSelected: () -> Unit
) {
   Box(
       modifier = Modifier
           .size(48.dp)
           .clip(CircleShape)
           .clickable {
               onColorSelected()
           }
           .background(colorPickerData.color)
           .padding(10.dp),
       contentAlignment = Alignment.Center
   ) {
       if (colorPickerData.isChecked) {
           Icon(painter = painterResource(R.drawable.ic_check_24),
               contentDescription = null,
               tint = Color.White
           )
       }
   }
}