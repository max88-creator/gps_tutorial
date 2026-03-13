package com.max_grank.gps_tutorial.main_screen.track.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.max_grank.gps_tutorial.R
import com.max_grank.gps_tutorial.ui.theme.Pink40
import com.max_grank.gps_tutorial.ui.theme.Purple40

@Preview
@Composable
fun TrackItemUi() {

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp)
        ) {
            Text(
                text = "Date: 12.03.2026",
                color = Pink40
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "Track name",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(5.dp))
            Text(text = "Time: 12:32:56",
                color = Purple40,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(5.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    text = "Distance: 12 km",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    painter = painterResource(R.drawable.baseline_delete_forever_24),
                    contentDescription = "Delete"
                )
            }
        }
    }
}