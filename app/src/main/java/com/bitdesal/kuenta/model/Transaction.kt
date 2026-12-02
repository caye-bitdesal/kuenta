package com.bitdesal.kuenta.model

data class Transaction(
    val id: String,
    val title: String,
    val recipientOrSender: String,
    val category: Category,
    val money: Money,
    val timestampFormatted: String,
    val status: TransactionStatus,
    val note: String? = null,
    val isDebit: Boolean = true,
    val referenceId: String = ""
)
