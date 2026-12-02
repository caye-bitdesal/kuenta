package com.bitdesal.kuenta.ui.screens.detail

import com.bitdesal.kuenta.model.Transaction

sealed interface TransactionDetailUiState {
    data object Loading : TransactionDetailUiState
    data class Error(val message: String) : TransactionDetailUiState
    data class Content(
        val transaction: Transaction,
        val timelineSteps: List<TimelineStep> = emptyList(),
        val note: String? = null,
        val isFavorite: Boolean = false
    ) : TransactionDetailUiState
}
