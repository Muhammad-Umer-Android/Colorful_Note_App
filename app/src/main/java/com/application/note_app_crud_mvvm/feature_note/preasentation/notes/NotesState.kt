package com.application.note_app_crud_mvvm.feature_note.preasentation.notes

import com.application.note_app_crud_mvvm.feature_note.domain.model.Note
import com.application.note_app_crud_mvvm.feature_note.domain.util.NoteOrder
import com.application.note_app_crud_mvvm.feature_note.domain.util.OrderType

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NotesState.kt
 */
data class NotesState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false
)