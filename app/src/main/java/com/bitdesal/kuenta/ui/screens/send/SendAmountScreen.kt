package com.bitdesal.kuenta.ui.screens.send

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.components.Keypad
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun SendAmountScreen(
    state: SendMoneyUiState.AmountEntry,
    onDigitClick: (Char) -> Unit,
    onBackspaceClick: () -> Unit,
    onContinueClick: () -> Unit,
    onCurrencyChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = Dimens.PaddingMedium),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Selected Contact Header Badge
            Surface(
                shape = RoundedCornerShape(Dimens.CornerRadiusLarge),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.padding(vertical = Dimens.PaddingSmall)
            ) {
                Row(
                    modifier = Modifier.padding(
                        horizontal = Dimens.PaddingMedium,
                        vertical = Dimens.PaddingSmall
                    ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AvatarBadge(
                        initials = state.selectedContact.initials,
                        size = Dimens.AvatarSmall
                    )
                    Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
                    Column {
                        Text(
                            text = state.selectedContact.name,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = state.selectedContact.handleOrNumber,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

            // Currency Dropdown & Formatted Amount Input Display
            CurrencySelectorDropdown(
                selectedCurrency = state.selectedCurrency,
                onCurrencySelected = onCurrencyChange
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            val displayAmount = Money(state.amountInMinorUnits, state.selectedCurrency).formatted
            Text(
                text = displayAmount,
                style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Bold),
                color = if (state.amountInMinorUnits > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            // Available Balance Indicator
            Text(
                text = "${stringResource(R.string.label_available_balance)}: ${state.availableBalance.formatted}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

        // Keypad and Continue Button
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Keypad(
                onDigitClick = onDigitClick,
                onBackspaceClick = onBackspaceClick
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            Button(
                onClick = onContinueClick,
                enabled = state.amountInMinorUnits > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin)
                    .padding(bottom = Dimens.PaddingMedium),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = stringResource(R.string.btn_continue),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

@Composable
private fun CurrencySelectorDropdown(
    selectedCurrency: String,
    onCurrencySelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val currencies = listOf("EUR", "USD", "GBP")

    Box {
        Surface(
            shape = RoundedCornerShape(Dimens.CornerRadiusSmall),
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier
                .defaultMinSize(minWidth = Dimens.TouchTargetMin, minHeight = Dimens.TouchTargetMin)
                .clickable { expanded = true }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingExtraSmall),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedCurrency,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.width(Dimens.SpacingExtraSmall))
                Icon(
                    imageVector = Icons.Rounded.ArrowDropDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            currencies.forEach { currency ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = when (currency) {
                                "EUR" -> stringResource(R.string.currency_eur)
                                "USD" -> stringResource(R.string.currency_usd)
                                "GBP" -> stringResource(R.string.currency_gbp)
                                else -> currency
                            }
                        )
                    },
                    onClick = {
                        onCurrencySelected(currency)
                        expanded = false
                    }
                )
            }
        }
    }
}

private val sampleContact = Contact(
    id = "1",
    name = "Elena Rostova",
    initials = "ER",
    handleOrNumber = "@elena_r"
)

private val sampleAmountState = SendMoneyUiState.AmountEntry(
    selectedContact = sampleContact,
    amountInputString = "5000",
    amountInMinorUnits = 5000L,
    availableBalance = Money(118000, "EUR"),
    selectedCurrency = "EUR"
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendAmountScreenPhonePreview() {
    KuentaTheme {
        SendAmountScreen(
            state = sampleAmountState,
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendAmountScreenTabletPreview() {
    KuentaTheme {
        SendAmountScreen(
            state = sampleAmountState,
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {}
        )
    }
}
