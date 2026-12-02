package com.bitdesal.kuenta.ui.screens.send

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun SendMoneyFlowScreen(
    state: SendMoneyUiState,
    onSelectRecipient: (Contact) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onDigitClick: (Char) -> Unit,
    onBackspaceClick: () -> Unit,
    onContinueClick: () -> Unit,
    onCurrencyChange: (String) -> Unit,
    onToggleBiometricOverlay: (Boolean) -> Unit,
    onChangeDemoResult: (Boolean) -> Unit,
    onUpdateNote: (String) -> Unit,
    onConfirmSend: () -> Unit,
    onBackToHome: () -> Unit,
    onViewActivity: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            SendFlowHeader(
                state = state,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (state) {
                is SendMoneyUiState.RecipientSelection -> {
                    SendRecipientScreen(
                        state = state,
                        onSelectRecipient = onSelectRecipient,
                        onSearchQueryChange = onSearchQueryChange
                    )
                }
                is SendMoneyUiState.AmountEntry -> {
                    SendAmountScreen(
                        state = state,
                        onDigitClick = onDigitClick,
                        onBackspaceClick = onBackspaceClick,
                        onContinueClick = onContinueClick,
                        onCurrencyChange = onCurrencyChange
                    )
                }
                is SendMoneyUiState.Review -> {
                    SendReviewScreen(
                        state = state,
                        onUpdateNote = onUpdateNote,
                        onChangeDemoResult = onChangeDemoResult,
                        onToggleBiometricOverlay = onToggleBiometricOverlay,
                        onConfirmSend = onConfirmSend
                    )
                }
                is SendMoneyUiState.Result -> {
                    SendResultScreen(
                        state = state,
                        onBackToHome = onBackToHome,
                        onViewActivity = onViewActivity
                    )
                }
            }
        }
    }
}

@Composable
private fun SendFlowHeader(
    state: SendMoneyUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stepTitleRes = when (state) {
        is SendMoneyUiState.RecipientSelection -> R.string.send_step_select_contact
        is SendMoneyUiState.AmountEntry -> R.string.send_step_enter_amount
        is SendMoneyUiState.Review -> R.string.send_step_confirm
        is SendMoneyUiState.Result -> R.string.send_step_success
    }

    val progress = state.stepIndex / 4.0f

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (state.stepIndex in 2..3) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.btn_back),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(Dimens.IconLarge))
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = stringResource(R.string.step_indicator, state.stepIndex, 4),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(stepTitleRes),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(Dimens.IconLarge))
        }

        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
        )
    }
}

// Sample States for Previews
private val previewContact = Contact(id = "1", name = "Elena Rostova", initials = "ER", handleOrNumber = "@elena_r")

private val previewStep1 = SendMoneyUiState.RecipientSelection(
    recentContacts = listOf(previewContact),
    allContacts = listOf(previewContact),
    searchQuery = ""
)

private val previewStep2 = SendMoneyUiState.AmountEntry(
    selectedContact = previewContact,
    amountInputString = "5000",
    amountInMinorUnits = 5000L,
    availableBalance = Money(118000, "EUR")
)

private val previewStep3 = SendMoneyUiState.Review(
    selectedContact = previewContact,
    amount = Money(5000, "EUR"),
    transferFee = Money(0, "EUR"),
    total = Money(5000, "EUR"),
    note = "Dinner & drinks"
)

private val previewStep4 = SendMoneyUiState.Result(
    recipientContact = previewContact,
    sentAmount = Money(5000, "EUR"),
    isSuccess = true,
    transactionMessage = "Ref ID: #TXN-98412 • Sent instantly"
)

@Preview(name = "Step 1 Recipient Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Step 1 Recipient Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendMoneyFlowStep1Preview() {
    KuentaTheme {
        SendMoneyFlowScreen(
            state = previewStep1,
            onSelectRecipient = {},
            onSearchQueryChange = {},
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {},
            onToggleBiometricOverlay = {},
            onChangeDemoResult = {},
            onUpdateNote = {},
            onConfirmSend = {},
            onBackToHome = {},
            onViewActivity = {},
            onBackClick = {}
        )
    }
}

@Preview(name = "Step 2 Amount Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Step 2 Amount Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendMoneyFlowStep2Preview() {
    KuentaTheme {
        SendMoneyFlowScreen(
            state = previewStep2,
            onSelectRecipient = {},
            onSearchQueryChange = {},
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {},
            onToggleBiometricOverlay = {},
            onChangeDemoResult = {},
            onUpdateNote = {},
            onConfirmSend = {},
            onBackToHome = {},
            onViewActivity = {},
            onBackClick = {}
        )
    }
}

@Preview(name = "Step 3 Review Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Step 3 Review Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendMoneyFlowStep3Preview() {
    KuentaTheme {
        SendMoneyFlowScreen(
            state = previewStep3,
            onSelectRecipient = {},
            onSearchQueryChange = {},
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {},
            onToggleBiometricOverlay = {},
            onChangeDemoResult = {},
            onUpdateNote = {},
            onConfirmSend = {},
            onBackToHome = {},
            onViewActivity = {},
            onBackClick = {}
        )
    }
}

@Preview(name = "Step 4 Result Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Step 4 Result Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendMoneyFlowStep4Preview() {
    KuentaTheme {
        SendMoneyFlowScreen(
            state = previewStep4,
            onSelectRecipient = {},
            onSearchQueryChange = {},
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {},
            onToggleBiometricOverlay = {},
            onChangeDemoResult = {},
            onUpdateNote = {},
            onConfirmSend = {},
            onBackToHome = {},
            onViewActivity = {},
            onBackClick = {}
        )
    }
}

@Preview(name = "Tablet Flow Preview", device = Devices.TABLET, showBackground = true)
@Composable
fun SendMoneyFlowTabletPreview() {
    KuentaTheme {
        SendMoneyFlowScreen(
            state = previewStep3,
            onSelectRecipient = {},
            onSearchQueryChange = {},
            onDigitClick = {},
            onBackspaceClick = {},
            onContinueClick = {},
            onCurrencyChange = {},
            onToggleBiometricOverlay = {},
            onChangeDemoResult = {},
            onUpdateNote = {},
            onConfirmSend = {},
            onBackToHome = {},
            onViewActivity = {},
            onBackClick = {}
        )
    }
}
