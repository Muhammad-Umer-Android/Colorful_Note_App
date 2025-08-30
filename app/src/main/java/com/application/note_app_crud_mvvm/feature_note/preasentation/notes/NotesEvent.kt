package com.application.note_app_crud_mvvm.feature_note.preasentation.notes

import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import com.application.note_app_crud_mvvm.feature_note.domain.util.NoteOrder

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NotesEvent.kt
 */
sealed class NotesEvent {
    data class Order(val noteOrder: NoteOrder): NotesEvent()
    data class DeleteNote(val note: Note): NotesEvent()
    object RestoreNote: NotesEvent()
    object ToggleOrderSection: NotesEvent()
}