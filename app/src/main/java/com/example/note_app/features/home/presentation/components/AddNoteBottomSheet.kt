
package com.example.note_app.features.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.note_app.R
import com.example.note_app.features.home.domain.NoteDateHelper
import com.example.note_app.features.home.presentation.viewModel.NoteViewModel
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteBottomSheet(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit = {},
    viewModel: NoteViewModel,
) {
    val addNoteState by viewModel.uiState.collectAsStateWithLifecycle()

    var noteTitle by remember { mutableStateOf("") }
    var noteContent by remember { mutableStateOf("") }
    var noteTimestamp by remember { mutableStateOf(0L) }

    val noteColorOptions = listOf(
        Color(0xFFFFF3B0),
        Color(0xFFD9F2D0),
        Color(0xFFD6EAF8),
        Color(0xFFE8DDF5),
        Color(0xFFFFE0CC),
        Color(0xFFF8DCE5),
        Color(0xFFCDEDE8),
        Color(0xFFF5EBDD),
        Color(0xFFE8E8E8)
    )

    var noteColor by remember {
        mutableStateOf(noteColorOptions.first())
    }

    var showDialog by remember { mutableStateOf(false) }

    var titleError by remember { mutableStateOf<String?>(null) }
    var contentError by remember { mutableStateOf<String?>(null) }
    var dateError by remember { mutableStateOf<String?>(null) }

    val colorsScroll = rememberScrollState()
    val datePickerState = rememberDatePickerState()

    val isAddingNote = addNoteState.isAddingNote

    LaunchedEffect(addNoteState.isNoteAdded) {
        if (addNoteState.isNoteAdded) {
            viewModel.consumeNoteAdded()
            onDismiss()
        }
    }

    fun validateForm(): Boolean {
        titleError = if (noteTitle.isBlank()) {
            "Title is required"
        } else {
            null
        }

        contentError = if (noteContent.isBlank()) {
            "Content is required"
        } else {
            null
        }

        dateError = if (noteTimestamp == 0L) {
            "Please select a date"
        } else {
            null
        }

        return titleError == null &&
                contentError == null &&
                dateError == null
    }

    ModalBottomSheet(
        modifier = modifier,
        onDismissRequest = onDismiss,
        contentColor = Color.Black,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Add Note",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.weight(1f))

                IconButton(
                    onClick = {
                        showDialog = true
                    }
                ) {
                    Icon(
                        painter = painterResource(
                            R.drawable.outline_calendar_month_24
                        ),
                        contentDescription = "Select date"
                    )
                }
            }

            // Selected date
            if (noteTimestamp != 0L) {
                val selectedDate = remember(noteTimestamp) {
                    NoteDateHelper.utcMillisToDate(noteTimestamp)
                        .format(DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH))
                }

                Text(
                    text = selectedDate,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Date error
            if (dateError != null) {
                Text(
                    text = dateError!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Title
            CustomTextField(
                controller = noteTitle,
                onValueChange = {
                    noteTitle = it
                    titleError = null
                },
                label = "Title",
                error = titleError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Content
            CustomTextField(
                controller = noteContent,
                onValueChange = {
                    noteContent = it
                    contentError = null
                },
                label = "Content",
                singleLine = false,
                error = contentError
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Color selection
            Text(
                text = "Select Color",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(colorsScroll),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                noteColorOptions.forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .border(
                                width = 2.dp,
                                color = if (noteColor == color) {
                                    Color.Black
                                } else {
                                    Color.Transparent
                                },
                                shape = CircleShape
                            )
                            .background(color)
                            .clickable {
                                noteColor = color
                            }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (addNoteState.addNoteError != null) {
                Text(
                    text = addNoteState.addNoteError!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // Add note button
            Button(
                onClick = {
                    if (validateForm() && !isAddingNote) {
                        viewModel.addNote(
                            title = noteTitle.trim(),
                            content = noteContent.trim(),
                            color = noteColor.toArgb(),
                            date = NoteDateHelper.utcMillisToDate(noteTimestamp)
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isAddingNote,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                )
            ) {
                if (isAddingNote) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(text = "Add Note")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    // Date picker dialog
    if (showDialog) {
        CalenderDialog(
            onDismissRequest = {
                showDialog = false
            },
            datePickerState = datePickerState,
            onDateSelect = {
                noteTimestamp = datePickerState.selectedDateMillis ?: 0L
                dateError = null
                showDialog = false
            }
        )
    }
}
