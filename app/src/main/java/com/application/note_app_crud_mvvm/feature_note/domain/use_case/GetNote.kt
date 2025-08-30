package com.application.note_app_crud_mvvm.feature_note.domain.use_case

import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import com.application.note_app_crud_mvvm.feature_note.domain.repository.NoteRepository

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: GetNote.kt
 */
class GetNote(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}