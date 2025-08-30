package com.application.note_app_crud_mvvm.feature_note.preasentation.add_edit_note

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: NoteTextFieldState.kt
 */
data class NoteTextFieldState(
    val text: String = "",
    val hint: String = "",
    val isHintVisible: Boolean = true
)