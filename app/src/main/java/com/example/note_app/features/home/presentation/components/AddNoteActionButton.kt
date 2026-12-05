package com.example.note_app.features.home.presentation.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel

@Composable
fun AddNoteActionButton(modifier: Modifier = Modifier, viewModel: NoteViewModel){

    var showBottomSheet by remember {
        mutableStateOf(false)
    }

    IconButton(
        onClick = {
            showBottomSheet = true
        },
        modifier = Modifier
            .size(56.dp)
            .clip(
                CircleShape
            )
            .background(
                Color.Black
            )
    ) {
        Icon(
            painter = painterResource(R.drawable.baseline_add_24),
            contentDescription = "Add Note",
            tint = Color.White,
        )
    }

    if(showBottomSheet){
        AddNoteBottomSheet(
            onDismiss = {
                showBottomSheet = false
            },
            modifier = modifier,
            viewModel = viewModel
        )
    }

}
