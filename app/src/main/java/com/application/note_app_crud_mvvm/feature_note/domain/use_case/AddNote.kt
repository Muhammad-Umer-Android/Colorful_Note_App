package com.application.note_app_crud_mvvm.feature_note.domain.use_case

import com.application.note_app_crud_mvvm.feature_note.domain.model.InvalidNoteException
import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import com.application.note_app_crud_mvvm.feature_note.domain.repository.NoteRepository

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: AddNote.kt
 */
class AddNote(
    private val repository: NoteRepository
) {

    @Throws(InvalidNoteException::class)
    suspend operator fun invoke(note: Note) {
        if(note.title.isBlank()) {
            throw InvalidNoteException("The title of the note can't be empty.")
        }
        if(note.content.isBlank()) {
            throw InvalidNoteException("The content of the note can't be empty.")
        }
        repository.insertNote(note)
    }
}