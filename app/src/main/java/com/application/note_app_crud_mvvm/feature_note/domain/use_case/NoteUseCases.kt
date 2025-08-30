package com.application.note_app_crud_mvvm.feature_note.domain.use_case

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NoteUseCases.kt
 */
data class NoteUseCases(
    val getNotes: GetNotes,
    val deleteNote: DeleteNote,
    val addNote: AddNote,
    val getNote: GetNote
)
