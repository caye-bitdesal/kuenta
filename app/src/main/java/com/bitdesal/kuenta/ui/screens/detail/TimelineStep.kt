package com.bitdesal.kuenta.ui.screens.detail

data class TimelineStep(
    val title: String,
    val timestamp: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean = false
)
