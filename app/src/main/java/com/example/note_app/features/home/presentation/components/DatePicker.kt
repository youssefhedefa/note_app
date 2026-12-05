package com.example.note_app.features.home.presentation.components

import android.graphics.Color
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel
import com.example.note_app.ui.theme.black
import com.example.note_app.ui.theme.grey
import com.example.note_app.ui.theme.white
import java.time.LocalDate


@Composable

fun DatePickerComponent(noteViewMode : NoteViewModel){
    val currentDay = LocalDate.now()
    val daysList = listOf(
        currentDay.minusDays(2),
        currentDay.minusDays(1),
        currentDay,
        currentDay.plusDays(1),
        currentDay.plusDays(2),
        currentDay.plusDays(3),
        currentDay.plusDays(4),
        currentDay.plusDays(5),
        currentDay.plusDays(6),
    )

    val selectedDay by noteViewMode.selectedDay.collectAsStateWithLifecycle()

    LazyRow(
        modifier = Modifier.padding(top = 12.dp),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp
        ),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(daysList.size) {
            DatePickerItem(
                isSelected = selectedDay == daysList[it],
                date = daysList[it],
                onClick = {
                    noteViewMode.emitNewDate(daysList[it])
                }
            )
        }
    }

}

@Composable
fun DatePickerItem(isSelected: Boolean = false ,date: LocalDate, onClick: () -> Unit){
    Column(
        modifier = Modifier.clip(
            RoundedCornerShape(18.dp)
        ).background(if(isSelected) black else white).border(
            if(isSelected) 0.dp else 1.dp,
            grey,
            RoundedCornerShape(18.dp)
        ).clickable(onClick = {
            onClick()
        }).padding(
            horizontal = 8.dp,
            vertical = 8.dp
        ),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        val day = date.dayOfMonth
        val dayOfWeek = date.dayOfWeek.name.substring(0,3)
        val month = date.month.name.substring(0,3)

        Text(
            dayOfWeek,
            color = if(isSelected) white else black,
            )
        Text(
            day.toString(),
            color = if(isSelected) white else black,
            )
        Text(
            month,
            color = if(isSelected) white else black,
            )

    }
}
