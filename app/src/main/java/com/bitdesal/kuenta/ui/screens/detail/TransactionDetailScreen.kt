package com.bitdesal.kuenta.ui.screens.detail

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.ReportProblem
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.model.Transaction
import com.bitdesal.kuenta.model.TransactionStatus
import com.bitdesal.kuenta.ui.components.AmountText
import com.bitdesal.kuenta.ui.components.ErrorState
import com.bitdesal.kuenta.ui.components.SkeletonRow
import com.bitdesal.kuenta.ui.components.StatusBadge
import com.bitdesal.kuenta.ui.screens.activity.ActivityScreen
import com.bitdesal.kuenta.ui.screens.activity.ActivityUiState
import com.bitdesal.kuenta.ui.screens.send.AvatarBadge
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun TransactionDetailScreen(
    state: TransactionDetailUiState,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onEditNoteClick: () -> Unit,
    onReportProblemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            DetailTopBar(
                isFavorite = (state as? TransactionDetailUiState.Content)?.isFavorite ?: false,
                onBackClick = onBackClick,
                onFavoriteClick = onFavoriteClick
            )
        }
    ) { paddingValues ->
        when (state) {
            is TransactionDetailUiState.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(Dimens.PaddingMedium)
                ) {
                    repeat(5) {
                        SkeletonRow()
                        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                    }
                }
            }
            is TransactionDetailUiState.Error -> {
                ErrorState(
                    message = state.message,
                    onRetryClick = {},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is TransactionDetailUiState.Content -> {
                DetailContent(
                    state = state,
                    onEditNoteClick = onEditNoteClick,
                    onReportProblemClick = onReportProblemClick,
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}

@Composable
private fun DetailTopBar(
    isFavorite: Boolean,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBackClick) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = stringResource(R.string.btn_back),
                tint = MaterialTheme.colorScheme.onBackground
            )
        }

        Text(
            text = stringResource(R.string.title_transaction_detail),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )

        IconButton(onClick = onFavoriteClick) {
            Icon(
                imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                contentDescription = stringResource(R.string.content_desc_favorite),
                tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun DetailContent(
    state: TransactionDetailUiState.Content,
    onEditNoteClick: () -> Unit,
    onReportProblemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val transaction = state.transaction
    val initials = transaction.recipientOrSender.take(2).uppercase()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = Dimens.PaddingMedium,
            vertical = Dimens.PaddingSmall
        ),
        verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
    ) {
        // Main Overview Card
        item(key = "overview_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dimens.CornerRadiusLarge),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.PaddingLarge),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AvatarBadge(
                        initials = initials,
                        size = Dimens.AvatarLarge
                    )

                    Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

                    Text(
                        text = transaction.recipientOrSender,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(Dimens.SpacingExtraSmall))

                    Text(
                        text = transaction.title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

                    AmountText(
                        money = transaction.money,
                        includeSign = true,
                        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

                    StatusBadge(status = transaction.status)
                }
            }
        }

        // Details Breakdown Card
        item(key = "details_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.PaddingMedium),
                    verticalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
                ) {
                    DetailRow(
                        label = stringResource(R.string.label_date),
                        value = transaction.timestampFormatted
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    DetailRow(
                        label = stringResource(R.string.label_category),
                        value = stringResource(getCategoryNameRes(transaction.category))
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    DetailRow(
                        label = stringResource(R.string.label_payment_method),
                        value = stringResource(R.string.payment_method_kuenta_balance)
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    DetailRow(
                        label = stringResource(R.string.label_reference_id),
                        value = if (transaction.referenceId.isNotBlank()) transaction.referenceId else "#TXN-98412"
                    )
                }
            }
        }

        // Transfer Timeline Card
        if (state.timelineSteps.isNotEmpty()) {
            item(key = "timeline_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.PaddingMedium)
                    ) {
                        Text(
                            text = stringResource(R.string.label_transfer_timeline),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

                        state.timelineSteps.forEachIndexed { index, step ->
                            TimelineStepRow(
                                step = step,
                                isLast = index == state.timelineSteps.lastIndex
                            )
                        }
                    }
                }
            }
        }

        // Note Card
        item(key = "note_card") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.PaddingMedium)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.label_note),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        TextButton(onClick = onEditNoteClick) {
                            Icon(
                                imageVector = Icons.Rounded.EditNote,
                                contentDescription = null,
                                modifier = Modifier.size(Dimens.IconSmall)
                            )
                            Spacer(modifier = Modifier.width(Dimens.SpacingExtraSmall))
                            Text(
                                text = if (!state.note.isNullOrEmpty()) {
                                    stringResource(R.string.btn_edit_note)
                                } else {
                                    stringResource(R.string.btn_add_note)
                                },
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(Dimens.SpacingExtraSmall))

                    Text(
                        text = if (!state.note.isNullOrEmpty()) state.note else stringResource(R.string.hint_add_note),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (!state.note.isNullOrEmpty()) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Report a Problem Row
        item(key = "report_problem") {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin)
                    .clickable(onClick = onReportProblemClick),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.PaddingMedium),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ReportProblem,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(Dimens.IconMedium)
                    )
                    Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
                    Text(
                        text = stringResource(R.string.btn_report_problem),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.PaddingExtraSmall),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun TimelineStepRow(
    step: TimelineStep,
    isLast: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = if (step.isCompleted || step.isCurrent) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (step.isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(32.dp)
                        .background(
                            color = if (step.isCompleted) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outlineVariant
                            }
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(Dimens.SpacingMedium))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = step.title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = if (step.isCurrent || step.isCompleted) FontWeight.Bold else FontWeight.Normal
                ),
                color = if (step.isCurrent || step.isCompleted) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = step.timestamp,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
        }
    }
}

private fun getCategoryNameRes(category: Category): Int = when (category) {
    Category.Transfers -> R.string.category_transfers
    Category.Shopping -> R.string.category_shopping
    Category.Food -> R.string.category_food
    Category.Transport -> R.string.category_transport
    Category.Subscriptions -> R.string.category_subscriptions
    Category.Utilities -> R.string.category_utilities
    Category.Income -> R.string.category_income
    Category.General -> R.string.category_general
}

// Sample Data for Previews
private val sampleTransactionDetail = Transaction(
    id = "1",
    title = "Mercadona S.A.",
    recipientOrSender = "Elena Rostova",
    category = Category.Food,
    money = Money(-5000, "EUR"),
    timestampFormatted = "14 Oct 2024, 14:20",
    status = TransactionStatus.Completed,
    note = "Test",
    referenceId = "#TXN-98412"
)

private val sampleTimelineSteps = listOf(
    TimelineStep(title = "Transfer Created", timestamp = "14:18", isCompleted = true),
    TimelineStep(title = "Processing with Bank", timestamp = "14:19", isCompleted = true),
    TimelineStep(title = "Completed", timestamp = "14:20", isCompleted = true, isCurrent = true)
)

private val sampleDetailContentState = TransactionDetailUiState.Content(
    transaction = sampleTransactionDetail,
    timelineSteps = sampleTimelineSteps,
    note = "Test",
    isFavorite = true
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun TransactionDetailScreenPhonePreview() {
    KuentaTheme {
        TransactionDetailScreen(
            state = sampleDetailContentState,
            onBackClick = {},
            onFavoriteClick = {},
            onEditNoteClick = {},
            onReportProblemClick = {}
        )
    }
}

@Preview(name = "Tablet 2-Pane Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet 2-Pane Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ActivityWithDetailTabletPreview() {
    val sampleActivityState = ActivityUiState.Content(
        searchQuery = "",
        selectedCategory = null,
        transactionsGroupedByDate = mapOf(
            "TODAY" to listOf(sampleTransactionDetail)
        )
    )

    KuentaTheme {
        Row(modifier = Modifier.fillMaxSize()) {
            ActivityScreen(
                state = sampleActivityState,
                onSearchQueryChange = {},
                onCategorySelect = {},
                onTransactionClick = {},
                onRefresh = {},
                modifier = Modifier.weight(1f)
            )
            TransactionDetailScreen(
                state = sampleDetailContentState,
                onBackClick = {},
                onFavoriteClick = {},
                onEditNoteClick = {},
                onReportProblemClick = {},
                modifier = Modifier.weight(1f)
            )
        }
    }
}
