package com.bitdesal.kuenta.ui.navigation

import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.model.Transaction
import com.bitdesal.kuenta.model.TransactionStatus
import com.bitdesal.kuenta.ui.screens.detail.TimelineStep
import com.bitdesal.kuenta.ui.screens.detail.TransactionDetailUiState
import com.bitdesal.kuenta.ui.screens.home.HomeUiState
import com.bitdesal.kuenta.ui.screens.profile.ProfileUiState
import com.bitdesal.kuenta.ui.screens.send.SendMoneyUiState

internal object DemoData {
    val transactions = listOf(
        Transaction(
            id = "1",
            title = "Supermarket Mercadona",
            recipientOrSender = "Mercadona S.A.",
            category = Category.Food,
            money = Money(-4230, "EUR"),
            timestampFormatted = "14:20",
            status = TransactionStatus.Completed,
            isDebit = true,
            referenceId = "#TXN-98412"
        ),
        Transaction(
            id = "2",
            title = "Salary Transfer",
            recipientOrSender = "Acme Corp",
            category = Category.Income,
            money = Money(250000, "EUR"),
            timestampFormatted = "09:00",
            status = TransactionStatus.Completed,
            isDebit = false,
            referenceId = "#TXN-98413"
        ),
        Transaction(
            id = "3",
            title = "Netflix Subscription",
            recipientOrSender = "Netflix",
            category = Category.Subscriptions,
            money = Money(-1599, "EUR"),
            timestampFormatted = "Yesterday",
            status = TransactionStatus.Pending,
            isDebit = true,
            referenceId = "#TXN-98414"
        )
    )

    val contacts = listOf(
        Contact(
            id = "1",
            name = "Elena Rostova",
            initials = "ER",
            handleOrNumber = "@elena_r",
            isRecent = true
        ),
        Contact(
            id = "2",
            name = "Carlos Mendez",
            initials = "CM",
            handleOrNumber = "+34 612 345 678",
            isRecent = true
        ),
        Contact(
            id = "3",
            name = "Sofia Chen",
            initials = "SC",
            handleOrNumber = "@sofiac",
            isRecent = true
        ),
        Contact(
            id = "4",
            name = "David Gomez",
            initials = "DG",
            handleOrNumber = "@david_g",
            isRecent = false
        ),
        Contact(
            id = "5",
            name = "Ana Martinez",
            initials = "AM",
            handleOrNumber = "+34 699 888 777",
            isRecent = false
        )
    )

    fun homeSuccess() = HomeUiState.Success(
        totalBalance = Money(1245000, "EUR"),
        availableBalance = Money(1180000, "EUR"),
        currency = "EUR",
        isBalanceVisible = true,
        recentTransactions = transactions,
        isOffline = false,
        activeDialog = null
    )

    fun profileContent() = ProfileUiState.Content(
        userName = "Maya Alvarez",
        userEmail = "maya@kuenta.app",
        accountType = "Personal",
        isDarkMode = false,
        currentLanguage = "English"
    )

    fun sendRecipientSelection() = SendMoneyUiState.RecipientSelection(
        recentContacts = contacts.filter { it.isRecent },
        allContacts = contacts
    )

    fun transactionDetail(transactionId: String): TransactionDetailUiState {
        val transaction = transactions.find { it.id == transactionId }
            ?: return TransactionDetailUiState.Error("Transaction not found")

        return TransactionDetailUiState.Content(
            transaction = transaction,
            timelineSteps = listOf(
                TimelineStep(
                    title = "Initiated",
                    timestamp = "Today · 14:18",
                    isCompleted = true
                ),
                TimelineStep(
                    title = "Processing",
                    timestamp = "Today · 14:19",
                    isCompleted = true,
                    isCurrent = transaction.status == TransactionStatus.Pending
                ),
                TimelineStep(
                    title = "Completed",
                    timestamp = if (transaction.status == TransactionStatus.Completed) {
                        "Today · 14:20"
                    } else {
                        "Pending"
                    },
                    isCompleted = transaction.status == TransactionStatus.Completed,
                    isCurrent = transaction.status == TransactionStatus.Completed
                )
            )
        )
    }
}
