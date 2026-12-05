package com.example.note_app.features.home.data.dataSource.localDataSource.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note

@Dao
interface NoteDao {

    @Insert
    suspend fun insertNote(note: Note): Long

    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Int): Note?

    @Query("DELETE FROM notes WHERE id = :noteId")
    suspend fun deleteNoteById(noteId: Int)

    @Query("SELECT * FROM notes WHERE dateEpochDay = :epochDay ORDER BY timestamp ASC")
    suspend fun getNotesByDay(epochDay: Long): List<Note>
}