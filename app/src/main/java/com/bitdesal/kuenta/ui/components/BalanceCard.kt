package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme
import com.bitdesal.kuenta.ui.theme.customColors

@Composable
fun BalanceCard(
    totalBalance: Money,
    availableBalance: Money?,
    selectedCurrency: String,
    isBalanceVisible: Boolean,
    onToggleVisibility: () -> Unit,
    onCurrencySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val gradientBrush = Brush.horizontalGradient(
        colors = listOf(
            MaterialTheme.customColors.headerGradientStart,
            MaterialTheme.customColors.headerGradientEnd
        )
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimens.CornerRadiusLarge),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.ElevationMedium)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = gradientBrush)
                .padding(Dimens.PaddingLarge)
        ) {
            Column {
                // Header row: Label & Visibility Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.label_total_balance),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )

                    IconButton(
                        onClick = onToggleVisibility,
                        modifier = Modifier.size(Dimens.TouchTargetMin)
                    ) {
                        Icon(
                            imageVector = if (isBalanceVisible) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = stringResource(R.string.content_desc_toggle_visibility),
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

                // Main Amount
                val amountDisplay = if (isBalanceVisible) {
                    totalBalance.formatted
                } else {
                    "••••••••"
                }

                Text(
                    text = amountDisplay,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

                // Available to spend subtitle
                if (availableBalance != null) {
                    val availableText = if (isBalanceVisible) {
                        "${stringResource(R.string.label_available_balance)}: ${availableBalance.formatted}"
                    } else {
                        "${stringResource(R.string.label_available_balance)}: ••••••••"
                    }
                    Text(
                        text = availableText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.80f)
                    )
                }

                Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

                // Currency selector chips (EUR, USD, GBP)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    listOf("EUR", "USD", "GBP").forEach { currency ->
                        val isSelected = currency.equals(selectedCurrency, ignoreCase = true)
                        FilterChip(
                            selected = isSelected,
                            onClick = { onCurrencySelected(currency) },
                            label = {
                                Text(
                                    text = currency,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    )
                                )
                            },
                            modifier = Modifier.defaultMinSize(minHeight = Dimens.TouchTargetMin),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color.White,
                                selectedLabelColor = MaterialTheme.customColors.headerGradientStart,
                                containerColor = Color.White.copy(alpha = 0.15f),
                                labelColor = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun BalanceCardPreview() {
    KuentaTheme {
        BalanceCard(
            totalBalance = Money(1245000, "EUR"),
            availableBalance = Money(1180000, "EUR"),
            selectedCurrency = "EUR",
            isBalanceVisible = true,
            onToggleVisibility = {},
            onCurrencySelected = {}
        )
    }
}
