package com.bitdesal.kuenta.ui.screens.send

import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.model.Money

sealed interface SendMoneyUiState {
    val stepIndex: Int
    val totalSteps: Int get() = 4

    data class RecipientSelection(
        val recentContacts: List<Contact> = emptyList(),
        val allContacts: List<Contact> = emptyList(),
        val searchQuery: String = ""
    ) : SendMoneyUiState {
        override val stepIndex: Int = 1
    }

    data class AmountEntry(
        val selectedContact: Contact,
        val amountInputString: String = "0",
        val amountInMinorUnits: Long = 0L,
        val availableBalance: Money = Money(118000, "EUR"),
        val selectedCurrency: String = "EUR"
    ) : SendMoneyUiState {
        override val stepIndex: Int = 2
    }

    data class Review(
        val selectedContact: Contact,
        val amount: Money,
        val transferFee: Money = Money(0, amount.currency),
        val total: Money = amount,
        val note: String = "",
        val demoPaymentResultSuccess: Boolean = true,
        val showFingerprintOverlay: Boolean = false
    ) : SendMoneyUiState {
        override val stepIndex: Int = 3
    }

    data class Result(
        val recipientContact: Contact,
        val sentAmount: Money,
        val isSuccess: Boolean,
        val transactionMessage: String
    ) : SendMoneyUiState {
        override val stepIndex: Int = 4
    }
}
