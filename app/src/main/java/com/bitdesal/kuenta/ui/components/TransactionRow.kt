package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Receipt
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Subscriptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.model.Transaction
import com.bitdesal.kuenta.model.TransactionStatus
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme
import com.bitdesal.kuenta.ui.theme.customColors

@Composable
fun TransactionRow(
    transaction: Transaction,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = Dimens.TouchTargetMin),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Category Icon / Avatar
            Box(
                modifier = Modifier
                    .size(Dimens.AvatarMedium)
                    .background(
                        color = MaterialTheme.customColors.chipBackground,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getCategoryIcon(transaction.category),
                    contentDescription = stringResource(R.string.content_desc_category_icon),
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(Dimens.IconMedium)
                )
            }

            Spacer(modifier = Modifier.width(Dimens.SpacingMedium))

            // Title & Subtitle
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = transaction.title.ifEmpty { transaction.recipientOrSender },
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                
                val categoryName = getCategoryLabel(transaction.category)
                Text(
                    text = "$categoryName • ${transaction.timestampFormatted}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(Dimens.SpacingSmall))

            // Amount & Status Badge
            Column(
                horizontalAlignment = Alignment.End
            ) {
                val displayMoney = if (transaction.isDebit && transaction.money.amount > 0) {
                    Money(-transaction.money.amount, transaction.money.currency)
                } else {
                    transaction.money
                }

                AmountText(
                    money = displayMoney,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )

                if (transaction.status !is TransactionStatus.Completed) {
                    Spacer(modifier = Modifier.size(4.dp))
                    StatusBadge(status = transaction.status)
                }
            }
        }
    }
}

@Composable
fun getCategoryIcon(category: Category): ImageVector {
    return when (category) {
        Category.Transfers -> Icons.AutoMirrored.Rounded.CompareArrows
        Category.Shopping -> Icons.Rounded.ShoppingBag
        Category.Food -> Icons.Rounded.Restaurant
        Category.Transport -> Icons.Rounded.DirectionsCar
        Category.Subscriptions -> Icons.Rounded.Subscriptions
        Category.Utilities -> Icons.Rounded.Receipt
        Category.Income -> Icons.Rounded.ArrowDownward
        Category.General -> Icons.Rounded.Category
    }
}

@Composable
fun getCategoryLabel(category: Category): String {
    val resId = when (category) {
        Category.Transfers -> R.string.category_transfers
        Category.Shopping -> R.string.category_shopping
        Category.Food -> R.string.category_food
        Category.Transport -> R.string.category_transport
        Category.Subscriptions -> R.string.category_subscriptions
        Category.Utilities -> R.string.category_utilities
        Category.Income -> R.string.category_income
        Category.General -> R.string.category_general
    }
    return stringResource(resId)
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun TransactionRowPreview() {
    KuentaTheme {
        Column {
            TransactionRow(
                transaction = Transaction(
                    id = "1",
                    title = "Supermarket Mercadona",
                    recipientOrSender = "Mercadona S.A.",
                    category = Category.Food,
                    money = Money(-4230, "EUR"),
                    timestampFormatted = "14:20",
                    status = TransactionStatus.Completed,
                    isDebit = true
                ),
                onClick = {}
            )
            TransactionRow(
                transaction = Transaction(
                    id = "2",
                    title = "Salary Transfer",
                    recipientOrSender = "Acme Corp",
                    category = Category.Income,
                    money = Money(250000, "EUR"),
                    timestampFormatted = "09:00",
                    status = TransactionStatus.Pending,
                    isDebit = false
                ),
                onClick = {}
            )
        }
    }
}
