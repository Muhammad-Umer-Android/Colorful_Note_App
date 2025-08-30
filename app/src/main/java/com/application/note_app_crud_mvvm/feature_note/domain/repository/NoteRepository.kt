package com.application.note_app_crud_mvvm.feature_note.domain.repository

import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NoteRepository.kt
 */
interface NoteRepository {

    fun getNotes() : Flow<List<Note>>

    suspend fun getNoteById(id : Int) : Note?

    suspend fun insertNote(note: Note)

    suspend fun deleteNote(note: Note)
}