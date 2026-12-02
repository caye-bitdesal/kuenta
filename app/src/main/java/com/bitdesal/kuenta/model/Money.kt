package com.bitdesal.kuenta.model

import java.util.Locale

data class Money(
    val amount: Long,
    val currency: String = "EUR"
) {
    val majorValue: Double
        get() = amount / 100.0

    val currencySymbol: String
        get() = when (currency.uppercase(Locale.ROOT)) {
            "EUR" -> "€"
            "USD" -> "$"
            "GBP" -> "£"
            else -> currency
        }

    val isNegative: Boolean
        get() = amount < 0

    val isPositive: Boolean
        get() = amount > 0

    val isZero: Boolean
        get() = amount == 0L

    fun format(includeSign: Boolean = false): String {
        val absAmount = Math.abs(amount)
        val units = absAmount / 100
        val decimals = absAmount % 100
        val formattedNumber = String.format(Locale.US, "%d.%02d", units, decimals)
        val signStr = when {
            amount < 0 -> "-"
            includeSign && amount > 0 -> "+"
            else -> ""
        }
        return "$signStr$currencySymbol$formattedNumber"
    }

    val formatted: String
        get() = format(includeSign = false)

    val formattedSigned: String
        get() = format(includeSign = true)

    operator fun plus(other: Money): Money {
        require(currency == other.currency) { "Cannot add different currencies: $currency and ${other.currency}" }
        return Money(amount + other.amount, currency)
    }

    operator fun minus(other: Money): Money {
        require(currency == other.currency) { "Cannot subtract different currencies: $currency and ${other.currency}" }
        return Money(amount - other.amount, currency)
    }

    operator fun unaryMinus(): Money = Money(-amount, currency)
}
