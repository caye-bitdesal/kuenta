package com.bitdesal.kuenta.ui.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AddCard
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.RequestPage
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.model.Transaction
import com.bitdesal.kuenta.model.TransactionStatus
import com.bitdesal.kuenta.ui.components.BalanceCard
import com.bitdesal.kuenta.ui.components.EmptyState
import com.bitdesal.kuenta.ui.components.ErrorState
import com.bitdesal.kuenta.ui.components.OfflineBanner
import com.bitdesal.kuenta.ui.components.QuickActionButton
import com.bitdesal.kuenta.ui.components.SkeletonRow
import com.bitdesal.kuenta.ui.components.TransactionRow
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun HomeScreen(
    state: HomeUiState,
    onSendClick: () -> Unit,
    onRequestClick: () -> Unit,
    onTopUpClick: () -> Unit,
    onTransactionClick: (String) -> Unit,
    onSeeAllClick: () -> Unit,
    onToggleBalanceVisibility: () -> Unit,
    onCurrencySelected: (String) -> Unit,
    onCardDetailsClick: () -> Unit,
    onDismissDialog: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        when (state) {
            is HomeUiState.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(Dimens.PaddingMedium)
                ) {
                    repeat(6) {
                        SkeletonRow()
                        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                    }
                }
            }
            is HomeUiState.Error -> {
                ErrorState(
                    message = state.message,
                    onRetryClick = {},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is HomeUiState.Success -> {
                HomeContent(
                    state = state,
                    onSendClick = onSendClick,
                    onRequestClick = onRequestClick,
                    onTopUpClick = onTopUpClick,
                    onTransactionClick = onTransactionClick,
                    onSeeAllClick = onSeeAllClick,
                    onToggleBalanceVisibility = onToggleBalanceVisibility,
                    onCurrencySelected = onCurrencySelected,
                    onCardDetailsClick = onCardDetailsClick,
                    modifier = Modifier.padding(paddingValues)
                )

                // Dialog rendering
                state.activeDialog?.let { dialogState ->
                    HomeDialog(
                        dialogState = dialogState,
                        onDismiss = onDismissDialog
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeContent(
    state: HomeUiState.Success,
    onSendClick: () -> Unit,
    onRequestClick: () -> Unit,
    onTopUpClick: () -> Unit,
    onTransactionClick: (String) -> Unit,
    onSeeAllClick: () -> Unit,
    onToggleBalanceVisibility: () -> Unit,
    onCurrencySelected: (String) -> Unit,
    onCardDetailsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = Dimens.PaddingExtraLarge),
        verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
    ) {
        // Offline Banner
        if (state.isOffline) {
            item(key = "offline_banner") {
                OfflineBanner(
                    modifier = Modifier.padding(horizontal = Dimens.PaddingMedium)
                )
            }
        }

        // Balance Card
        item(key = "balance_card") {
            BalanceCard(
                totalBalance = state.totalBalance,
                availableBalance = state.availableBalance,
                selectedCurrency = state.currency,
                isBalanceVisible = state.isBalanceVisible,
                onToggleVisibility = onToggleBalanceVisibility,
                onCurrencySelected = onCurrencySelected,
                modifier = Modifier.padding(horizontal = Dimens.PaddingMedium)
            )
        }

        // Quick Actions Row
        item(key = "quick_actions") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                QuickActionButton(
                    icon = Icons.AutoMirrored.Rounded.Send,
                    label = stringResource(R.string.action_send),
                    onClick = onSendClick
                )
                QuickActionButton(
                    icon = Icons.Rounded.RequestPage,
                    label = stringResource(R.string.action_request),
                    onClick = onRequestClick
                )
                QuickActionButton(
                    icon = Icons.Rounded.AddCard,
                    label = stringResource(R.string.action_top_up),
                    onClick = onTopUpClick
                )
            }
        }

        // Quick Promo Cards Row
        item(key = "promo_cards") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium),
                verticalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
            ) {
                // Your Kuenta Card Promo
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onCardDetailsClick() },
                    shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.PaddingMedium),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CreditCard,
                            contentDescription = stringResource(R.string.card_title_kuenta),
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(Dimens.IconLarge)
                        )
                        Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
                        Column {
                            Text(
                                text = stringResource(R.string.card_title_kuenta),
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.card_subtitle_kuenta),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Small moments. Safe money. Promo
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.PaddingMedium),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Savings,
                            contentDescription = stringResource(R.string.card_title_safe_money),
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(Dimens.IconLarge)
                        )
                        Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
                        Column {
                            Text(
                                text = stringResource(R.string.card_title_safe_money),
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = stringResource(R.string.card_subtitle_safe_money),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Recent Activity Section Header
        item(key = "recent_activity_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.label_recent_activity),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                TextButton(onClick = onSeeAllClick) {
                    Text(
                        text = stringResource(R.string.label_see_all),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Recent Activity Transactions List
        if (state.recentTransactions.isEmpty()) {
            item(key = "empty_transactions") {
                EmptyState(
                    title = stringResource(R.string.empty_transactions),
                    subtitle = stringResource(R.string.empty_activity_subtitle)
                )
            }
        } else {
            items(
                items = state.recentTransactions,
                key = { it.id },
                contentType = { "transaction" }
            ) { transaction ->
                TransactionRow(
                    transaction = transaction,
                    onClick = { onTransactionClick(transaction.id) }
                )
            }
        }
    }
}

@Composable
private fun HomeDialog(
    dialogState: HomeDialogState,
    onDismiss: () -> Unit
) {
    val (titleRes, descRes) = when (dialogState) {
        HomeDialogState.RequestMoney -> Pair(R.string.dialog_title_request_money, R.string.dialog_desc_request_money)
        HomeDialogState.TopUp -> Pair(R.string.dialog_title_top_up, R.string.dialog_desc_top_up)
        HomeDialogState.CardDetails -> Pair(R.string.dialog_title_card_details, R.string.dialog_desc_card_details)
        HomeDialogState.SecurityInfo -> Pair(R.string.dialog_title_security_info, R.string.dialog_desc_security_info)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Text(
                text = stringResource(descRes),
                style = MaterialTheme.typography.bodyMedium
            )
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.btn_close))
            }
        }
    )
}

// Sample Data for Previews
private val sampleTransactions = listOf(
    Transaction(
        id = "1",
        title = "Supermarket Mercadona",
        recipientOrSender = "Mercadona S.A.",
        category = Category.Food,
        money = Money(-4230, "EUR"),
        timestampFormatted = "14:20",
        status = TransactionStatus.Completed,
        isDebit = true
    ),
    Transaction(
        id = "2",
        title = "Salary Transfer",
        recipientOrSender = "Acme Corp",
        category = Category.Income,
        money = Money(250000, "EUR"),
        timestampFormatted = "09:00",
        status = TransactionStatus.Completed,
        isDebit = false
    ),
    Transaction(
        id = "3",
        title = "Netflix Subscription",
        recipientOrSender = "Netflix",
        category = Category.Subscriptions,
        money = Money(-1599, "EUR"),
        timestampFormatted = "Yesterday",
        status = TransactionStatus.Pending,
        isDebit = true
    )
)

private val sampleHomeState = HomeUiState.Success(
    totalBalance = Money(1245000, "EUR"),
    availableBalance = Money(1180000, "EUR"),
    currency = "EUR",
    isBalanceVisible = true,
    recentTransactions = sampleTransactions,
    isOffline = false,
    activeDialog = null
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun HomeScreenPhonePreview() {
    KuentaTheme {
        HomeScreen(
            state = sampleHomeState,
            onSendClick = {},
            onRequestClick = {},
            onTopUpClick = {},
            onTransactionClick = {},
            onSeeAllClick = {},
            onToggleBalanceVisibility = {},
            onCurrencySelected = {},
            onCardDetailsClick = {},
            onDismissDialog = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun HomeScreenTabletPreview() {
    KuentaTheme {
        HomeScreen(
            state = sampleHomeState,
            onSendClick = {},
            onRequestClick = {},
            onTopUpClick = {},
            onTransactionClick = {},
            onSeeAllClick = {},
            onToggleBalanceVisibility = {},
            onCurrencySelected = {},
            onCardDetailsClick = {},
            onDismissDialog = {}
        )
    }
}
