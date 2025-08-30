package com.application.note_app_crud_mvvm.feature_note.preasentation.add_edit_note

import androidx.compose.ui.focus.FocusState

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: AddEditNoteEvent.kt
 */
sealed class AddEditNoteEvent{
    data class EnteredTitle(val value: String): AddEditNoteEvent()
    data class ChangeTitleFocus(val focusState: FocusState): AddEditNoteEvent()
    data class EnteredContent(val value: String): AddEditNoteEvent()
    data class ChangeContentFocus(val focusState: FocusState): AddEditNoteEvent()
    data class ChangeColor(val color: Int): AddEditNoteEvent()
    object SaveNote: AddEditNoteEvent()
}