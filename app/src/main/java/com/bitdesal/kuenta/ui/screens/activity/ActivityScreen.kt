package com.bitdesal.kuenta.ui.screens.activity

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import com.bitdesal.kuenta.ui.components.DateHeader
import com.bitdesal.kuenta.ui.components.EmptyState
import com.bitdesal.kuenta.ui.components.ErrorState
import com.bitdesal.kuenta.ui.components.FilterChipRow
import com.bitdesal.kuenta.ui.components.SkeletonRow
import com.bitdesal.kuenta.ui.components.TransactionRow
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun ActivityScreen(
    state: ActivityUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelect: (Category?) -> Unit,
    onTransactionClick: (String) -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header Title & Refresh Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.nav_activity),
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )

                IconButton(
                    onClick = onRefresh,
                    modifier = Modifier.padding(Dimens.PaddingExtraSmall)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = stringResource(R.string.btn_retry),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Search Bar & Filter Row if in Content or Empty state
            val currentQuery = (state as? ActivityUiState.Content)?.searchQuery ?: ""
            val selectedCategory = (state as? ActivityUiState.Content)?.selectedCategory

            OutlinedTextField(
                value = currentQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium),
                placeholder = {
                    Text(text = stringResource(R.string.hint_search_transactions))
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = stringResource(R.string.btn_search),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                trailingIcon = {
                    if (currentQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Rounded.Clear,
                                contentDescription = stringResource(R.string.content_desc_clear_search),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            FilterChipRow(
                selectedCategory = selectedCategory,
                onCategorySelected = onCategorySelect
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            // Body Area
            when (state) {
                is ActivityUiState.Loading -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(Dimens.PaddingMedium)
                    ) {
                        repeat(6) {
                            SkeletonRow()
                            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                        }
                    }
                }
                is ActivityUiState.Error -> {
                    ErrorState(
                        message = state.message,
                        onRetryClick = onRefresh,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                is ActivityUiState.Empty -> {
                    EmptyState(
                        title = stringResource(R.string.empty_activity_title),
                        subtitle = stringResource(R.string.empty_activity_subtitle),
                        actionLabel = stringResource(R.string.btn_retry),
                        onActionClick = onRefresh,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                is ActivityUiState.Content -> {
                    if (state.transactionsGroupedByDate.isEmpty()) {
                        EmptyState(
                            title = stringResource(R.string.empty_transactions),
                            subtitle = stringResource(R.string.empty_activity_subtitle),
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = Dimens.PaddingExtraLarge)
                        ) {
                            state.transactionsGroupedByDate.forEach { (dateGroup, transactions) ->
                                item(key = "header_$dateGroup") {
                                    DateHeader(dateText = dateGroup)
                                }

                                items(
                                    items = transactions,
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
                }
            }
        }
    }
}

// Sample Data for Activity Previews
private val sampleGroupedTransactions = mapOf(
    "TODAY" to listOf(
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
            title = "Uber Ride",
            recipientOrSender = "Uber B.V.",
            category = Category.Transport,
            money = Money(-1450, "EUR"),
            timestampFormatted = "11:15",
            status = TransactionStatus.Completed,
            isDebit = true
        )
    ),
    "YESTERDAY" to listOf(
        Transaction(
            id = "3",
            title = "Salary Transfer",
            recipientOrSender = "Acme Corp",
            category = Category.Income,
            money = Money(250000, "EUR"),
            timestampFormatted = "09:00",
            status = TransactionStatus.Completed,
            isDebit = false
        )
    )
)

private val sampleActivityContentState = ActivityUiState.Content(
    searchQuery = "",
    selectedCategory = null,
    transactionsGroupedByDate = sampleGroupedTransactions,
    isRefreshing = false
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ActivityScreenPhonePreview() {
    KuentaTheme {
        ActivityScreen(
            state = sampleActivityContentState,
            onSearchQueryChange = {},
            onCategorySelect = {},
            onTransactionClick = {},
            onRefresh = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ActivityScreenTabletPreview() {
    KuentaTheme {
        ActivityScreen(
            state = sampleActivityContentState,
            onSearchQueryChange = {},
            onCategorySelect = {},
            onTransactionClick = {},
            onRefresh = {}
        )
    }
}
