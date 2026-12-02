package com.bitdesal.kuenta.ui.screens.activity

import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.model.Transaction

sealed interface ActivityUiState {
    data object Loading : ActivityUiState
    data class Error(val message: String) : ActivityUiState
    data object Empty : ActivityUiState
    data class Content(
        val searchQuery: String = "",
        val selectedCategory: Category? = null,
        val transactionsGroupedByDate: Map<String, List<Transaction>> = emptyMap(),
        val isRefreshing: Boolean = false
    ) : ActivityUiState
}
