package com.bitdesal.kuenta.ui.screens.home

import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.model.Transaction

sealed interface HomeDialogState {
    data object RequestMoney : HomeDialogState
    data object TopUp : HomeDialogState
    data object CardDetails : HomeDialogState
    data object SecurityInfo : HomeDialogState
}

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Error(val message: String) : HomeUiState
    data class Success(
        val totalBalance: Money,
        val availableBalance: Money,
        val currency: String = "EUR",
        val isBalanceVisible: Boolean = true,
        val recentTransactions: List<Transaction> = emptyList(),
        val isOffline: Boolean = false,
        val activeDialog: HomeDialogState? = null
    ) : HomeUiState
}
