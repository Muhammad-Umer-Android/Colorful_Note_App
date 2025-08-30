package com.application.note_app_crud_mvvm.feature_note.data.repository

import com.application.note_app_crud_mvvm.feature_note.data.data_source.NoteDao
import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import com.application.note_app_crud_mvvm.feature_note.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NoteRepositoryImpl.kt
 */
class NoteRepositoryImpl(
    private val dao : NoteDao
) : NoteRepository {
    override fun getNotes(): Flow<List<Note>> {
        return dao.getNotes()
    }

    override suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)
    }

    override suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }
}