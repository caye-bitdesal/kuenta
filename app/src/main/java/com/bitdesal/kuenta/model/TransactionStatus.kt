package com.bitdesal.kuenta.model

sealed interface TransactionStatus {
    object Completed : TransactionStatus
    object Pending : TransactionStatus
    data class Failed(val reason: String) : TransactionStatus
}
