package com.application.note_app_crud_mvvm.feature_note.data.data_source

import androidx.room.Database
import androidx.room.RoomDatabase
import com.application.note_app_crud_mvvm.feature_note.domain.model.Note

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NoteDatabase.kt
 */
@Database( entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase : RoomDatabase() {
    abstract val noteDao: NoteDao

    companion object {
        const val DATABASE_NAME = "notes_db"
    }
}