package com.example.note_app.features.home.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.note_app.features.home.presentation.components.AddNoteActionButton
import com.example.note_app.features.home.presentation.components.CalenderButton
import com.example.note_app.features.home.presentation.components.DatePickerComponent
import com.example.note_app.features.home.presentation.components.DisplayNotesList
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel
import com.example.note_app.features.home.presentation.viewModel.NotesUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(modifier: Modifier = Modifier,navController: NavController, viewModel: NoteViewModel){
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(title = {
                Text(text = "Home")
            },
                actions = {
                    CalenderButton(viewModel)
                }
                )
        },
        floatingActionButton = { AddNoteActionButton(modifier=modifier, viewModel) }
    ) {
        innerPadding ->
        HomeScreenContent(
            modifier = modifier.padding(innerPadding),
            viewModel = viewModel
        )
    }
}

@Composable
fun HomeScreenContent(modifier: Modifier, viewModel: NoteViewModel) {
    Column(
        modifier = modifier
    ) {
        DatePickerComponent(noteViewMode = viewModel)
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            HomeScreenBody(
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun HomeScreenBody( viewModel: NoteViewModel){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        uiState.isLoading -> CircularProgressIndicator()
        uiState.error != null -> Text(uiState.error!!)
        uiState.notes.isEmpty() -> Text("No Notes")
        else -> DisplayNotesList(
            notes = uiState.notes,
            onDelete = { viewModel.deleteNote(it) }
        )
    }
}

