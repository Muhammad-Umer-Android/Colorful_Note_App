package com.application.note_app_crud_mvvm.feature_note.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.application.note_app_crud_mvvm.ui.theme.BabyBlue
import com.application.note_app_crud_mvvm.ui.theme.LightGreen
import com.application.note_app_crud_mvvm.ui.theme.RedOrange
import com.application.note_app_crud_mvvm.ui.theme.RedPink
import com.application.note_app_crud_mvvm.ui.theme.Violet

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: Note.kt
 */
@Entity
data class Note (
    val title : String,
    val content : String,
    val timestamp : Long,
    val color : Int,
    @PrimaryKey val id : Int? = null
){
    companion object{
        val noteColors = listOf(RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }

}

class InvalidNoteException(message: String) : Exception(message)