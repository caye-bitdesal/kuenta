package com.bitdesal.kuenta.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Home
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import com.bitdesal.kuenta.R
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

@Serializable
data object Activity : NavKey

@Serializable
data object Profile : NavKey

@Serializable
data object SendMoney : NavKey

@Serializable
data class TransactionDetail(val transactionId: String) : NavKey

data class TopLevelDestination(
    val key: NavKey,
    val labelRes: Int,
    val icon: ImageVector
)

val TopLevelDestinations = listOf(
    TopLevelDestination(
        key = Home,
        labelRes = R.string.nav_home,
        icon = Icons.Rounded.Home
    ),
    TopLevelDestination(
        key = Activity,
        labelRes = R.string.nav_activity,
        icon = Icons.AutoMirrored.Rounded.ReceiptLong
    ),
    TopLevelDestination(
        key = SendMoney,
        labelRes = R.string.nav_send,
        icon = Icons.AutoMirrored.Rounded.Send
    ),
    TopLevelDestination(
        key = Profile,
        labelRes = R.string.nav_profile,
        icon = Icons.Rounded.AccountCircle
    )
)

val TopLevelKeys: Set<NavKey> = TopLevelDestinations.map { it.key }.toSet()
