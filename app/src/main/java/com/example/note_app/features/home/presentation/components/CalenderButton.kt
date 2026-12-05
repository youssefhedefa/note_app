package com.example.note_app.features.home.presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.note_app.R
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun CalenderButton() {
    var showDialog by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf("") }

    if (selectedDate.isNotEmpty()) {
        DisplayDate(
            selectedDate = selectedDate, onDismissRequest = {
                selectedDate = ""
            })
    }

    Icon(
        painterResource(R.drawable.outline_calendar_month_24),
        contentDescription = "calender",
        modifier = Modifier
            .clip(
                CircleShape
            )
            .clickable(onClick = {
                showDialog = true
            })
            .padding(16.dp)
    )


    if (showDialog) {
        val datePickerState = rememberDatePickerState()

        CalenderDialog(
            onDismissRequest = { showDialog = false },
            datePickerState = datePickerState,
            onDateSelect = {
                selectedDate = it
                showDialog = false
            },
            )
    }

}

@Composable
fun DisplayDate(selectedDate: String, onDismissRequest: () -> Unit) {
    Surface(
        modifier = Modifier
            .border(
                1.dp, color = Color.Black, shape = RoundedCornerShape(32.dp)
            )
            .padding(
                vertical = 6.dp, horizontal = 10.dp
            )
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
        ) {
            Text(text = selectedDate)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                painterResource(R.drawable.outline_close_24),
                contentDescription = "close",
                modifier = Modifier
                    .width(16.dp)
                    .height(16.dp)
                    .clickable(onClick = {
                        onDismissRequest()
                    })
            )
        }
    }
}

