package com.bitdesal.kuenta.ui.screens.profile

sealed interface ProfileUiState {
    data object Loading : ProfileUiState
    data class Error(val message: String) : ProfileUiState
    data class Content(
        val userName: String,
        val userEmail: String,
        val accountType: String,
        val isDarkMode: Boolean,
        val currentLanguage: String,
        val showLanguageDialog: Boolean = false
    ) : ProfileUiState
}
