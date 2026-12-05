package com.example.note_app.features.home.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note

@Composable
fun NoteListItem(note: Note){

    val noteColor = if (note.color == 0) Color(0xFFFFF3B0) else Color(note.color)

    Card (
        elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(
            containerColor = noteColor,
            contentColor = Color.Black
            ),
        border = BorderStroke(1.dp, Color.Black),
        modifier = Modifier.padding(4.dp)
            .clip(
                RoundedCornerShape(12.dp)
            )
            .background(
                noteColor
        )

    ){
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)


        ){
            Text(text = note.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
                )

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = note.content,
                fontSize = 16.sp)



        }
    }
}