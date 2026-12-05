package com.example.note_app.features.home.domain

import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note
import com.example.note_app.features.home.data.repo.NotesRepo
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

class NoteDateHelper(private val repo: NotesRepo) {

    fun dateToEpochDay(date: LocalDate): Long = date.toEpochDay()

    fun epochDayToDate(epochDay: Long): LocalDate = LocalDate.ofEpochDay(epochDay)

    suspend fun getNotesForDate(date: LocalDate): List<Note> =
        repo.getNotesByDay(dateToEpochDay(date))

    companion object {
        fun utcMillisToDate(millis: Long): LocalDate =
            Instant.ofEpochMilli(millis).atZone(ZoneOffset.UTC).toLocalDate()
    }
}
