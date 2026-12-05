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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.note_app.R
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun CalenderButton(viewModel: NoteViewModel) {
    var showDialog by remember { mutableStateOf(false) }

    val selectedDay by viewModel.selectedDay.collectAsStateWithLifecycle()
    var selectedFromDialog by remember {
        mutableStateOf(false)
    }

    val toDay = LocalDate.now()

    if (selectedFromDialog) {
        DisplayDate(
            selectedDate = selectedDay.format(
                DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
            ),
            onDismissRequest = {
                viewModel.emitNewDate(toDay)
                selectedFromDialog = false
            }
        )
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
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDay
                .atStartOfDay(ZoneOffset.UTC)
                .toInstant()
                .toEpochMilli()
        )

        CalenderDialog(
            onDismissRequest = { showDialog = false },
            datePickerState = datePickerState,
            onDateSelect = { dateString ->
                viewModel.emitNewDate(LocalDate.parse(dateString))
                showDialog = false
                selectedFromDialog = true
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
