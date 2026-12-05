package com.example.note_app.features.home.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note
import com.example.note_app.features.home.data.repo.NotesRepo
import com.example.note_app.features.home.domain.NoteDateHelper
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate


data class NotesUiState(
    val isLoading: Boolean = false,
    val isAddingNote: Boolean = false,
    val isNoteAdded: Boolean = false,
    val isDeletingNote: Boolean = false,
    val notes: List<Note> = emptyList(),
    val error: String? = null,
    val addNoteError: String? = null,
    val deleteError: String? = null
)

class NoteViewModel(private val repo: NotesRepo) : ViewModel() {

    private val dateHelper = NoteDateHelper(repo)

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    private val _selectedDay = MutableStateFlow(LocalDate.now())
    val selectedDay: StateFlow<LocalDate> = _selectedDay.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadNotes(_selectedDay.value)
    }

    fun emitNewDate(date: LocalDate) {
        if (_selectedDay.value == date) return
        _selectedDay.value = date
        loadNotes(date)
    }

    private fun loadNotes(date: LocalDate) {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val notes = withContext(Dispatchers.IO) { dateHelper.getNotesForDate(date) }
                _uiState.value = _uiState.value.copy(isLoading = false, notes = notes)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun consumeNoteAdded() {
        _uiState.value = _uiState.value.copy(isNoteAdded = false)
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isDeletingNote = true, deleteError = null)
            try {
                withContext(Dispatchers.IO) { repo.deleteNoteById(note.id) }
                _uiState.value = _uiState.value.copy(
                    isDeletingNote = false,
                    notes = _uiState.value.notes.filterNot { it.id == note.id }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("NoteViewModel", "Error deleting note", e)
                _uiState.value = _uiState.value.copy(
                    isDeletingNote = false,
                    deleteError = e.message
                )
            }
        }
    }

    fun addNote(title: String, content: String, color: Int, date: LocalDate) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isAddingNote = true,
                addNoteError = null,
                isNoteAdded = false
            )
            try {
                val note = Note(
                    title = title,
                    content = content,
                    color = color,
                    dateEpochDay = dateHelper.dateToEpochDay(date)
                )
                withContext(Dispatchers.IO) { repo.insertNote(note) }
                _uiState.value = _uiState.value.copy(isAddingNote = false, isNoteAdded = true)
                loadNotes(_selectedDay.value)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("NoteViewModel", "Error adding note", e)
                _uiState.value = _uiState.value.copy(
                    isAddingNote = false,
                    addNoteError = e.message
                )
            }
        }
    }
}
