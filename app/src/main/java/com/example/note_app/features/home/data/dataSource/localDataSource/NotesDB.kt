package com.example.note_app.features.home.data.dataSource.localDataSource

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.note_app.features.home.data.dataSource.localDataSource.dao.NoteDao
import com.example.note_app.features.home.data.dataSource.localDataSource.entity.Note

@Database(entities = [Note::class], version = 2, exportSchema = false)
abstract class NotesDB : RoomDatabase() {

    abstract val noteDao: NoteDao

    companion object{
        @Volatile
        private var INSTANCE: NotesDB? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE notes ADD COLUMN dateEpochDay INTEGER NOT NULL DEFAULT 0")
                db.execSQL("UPDATE notes SET dateEpochDay = CAST(timestamp / 86400000 AS INTEGER)")
            }
        }

        fun getInstance(context: Context): NotesDB {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        NotesDB::class.java,
                        "notes_db"
                    ).addMigrations(MIGRATION_1_2).build()
                    INSTANCE = instance
                }
                return instance
            }
        }

    }

}