package com.application.note_app_crud_mvvm.feature_note.domain.util

/**
 * @Author: Umer Dev
 * @Created: 27/08/2025
 * @File: OrderType.kt
 */
sealed class OrderType {
    object Ascending : OrderType()
    object Descending : OrderType()
}