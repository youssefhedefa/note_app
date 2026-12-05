package com.example.note_app.features.home.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note

@Composable
fun DisplayNotesList(notes: List<Note>, onDelete: (Note) -> Unit){
    
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
        ) {
        items(notes.size) {
            NoteListItem(note = notes[it], onDelete = onDelete)
        }
    }
}