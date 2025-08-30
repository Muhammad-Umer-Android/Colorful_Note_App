package com.application.note_app_crud_mvvm.feature_note.preasentation.util

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: Screen.kt
 */
sealed class Screen(val route : String) {
    object NotesScreen : Screen("notes_screen")
    object AddEditNoteScreen : Screen("add_edit_note_screen")
}