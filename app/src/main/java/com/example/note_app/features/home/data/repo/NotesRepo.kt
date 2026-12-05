package com.example.note_app.features.home.data.repo

import com.example.note_app.features.home.data.dataSource.localDataSource.dao.NoteDao
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note

class NotesRepo(private val noteDao: NoteDao)  {

    suspend fun getNoteById(noteId: Int) = noteDao.getNoteById(noteId)

    suspend fun insertNote(note: Note) = noteDao.insertNote(note)

    suspend fun deleteNoteById(noteId: Int) = noteDao.deleteNoteById(noteId)

    suspend fun getNotesByDay(epochDay: Long): List<Note> = noteDao.getNotesByDay(epochDay)
}