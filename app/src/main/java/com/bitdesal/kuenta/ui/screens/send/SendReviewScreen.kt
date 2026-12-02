package com.bitdesal.kuenta.ui.screens.send

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Fingerprint
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun SendReviewScreen(
    state: SendMoneyUiState.Review,
    onUpdateNote: (String) -> Unit,
    onChangeDemoResult: (Boolean) -> Unit,
    onToggleBiometricOverlay: (Boolean) -> Unit,
    onConfirmSend: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = Dimens.PaddingMedium),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
        ) {
            // Main Review Card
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
                    verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
                ) {
                    // Recipient Header
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        AvatarBadge(
                            initials = state.selectedContact.initials,
                            size = Dimens.AvatarMedium
                        )
                        Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.selectedContact.name,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = state.selectedContact.handleOrNumber,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Breakdown Rows
                    ReviewDetailRow(
                        label = stringResource(R.string.label_amount),
                        value = state.amount.formatted
                    )

                    ReviewDetailRow(
                        label = stringResource(R.string.label_transfer_fee),
                        value = if (state.transferFee.isZero) stringResource(R.string.label_fee_free) else state.transferFee.formatted
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    ReviewDetailRow(
                        label = stringResource(R.string.label_total),
                        value = state.total.formatted,
                        isBold = true
                    )
                }
            }

            // Optional Note Text Field
            OutlinedTextField(
                value = state.note,
                onValueChange = onUpdateNote,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = stringResource(R.string.hint_enter_note))
                },
                label = {
                    Text(text = stringResource(R.string.label_note))
                },
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            // Demo Payment Result Selector (Success vs Failed)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.PaddingMedium)
                ) {
                    Text(
                        text = stringResource(R.string.label_demo_result),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
                    ) {
                        FilterChip(
                            selected = state.demoPaymentResultSuccess,
                            onClick = { onChangeDemoResult(true) },
                            label = { Text(text = stringResource(R.string.demo_result_success)) },
                            modifier = Modifier.defaultMinSize(minHeight = Dimens.TouchTargetMin)
                        )
                        FilterChip(
                            selected = !state.demoPaymentResultSuccess,
                            onClick = { onChangeDemoResult(false) },
                            label = { Text(text = stringResource(R.string.demo_result_failed)) },
                            modifier = Modifier.defaultMinSize(minHeight = Dimens.TouchTargetMin)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

        // Confirmation Actions
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimens.PaddingMedium),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
        ) {
            OutlinedButton(
                onClick = { onToggleBiometricOverlay(true) },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Fingerprint,
                    contentDescription = null,
                    modifier = Modifier.size(Dimens.IconMedium)
                )
                Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
                Text(
                    text = stringResource(R.string.btn_confirm_biometric),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Button(
                onClick = onConfirmSend,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = null,
                    modifier = Modifier.size(Dimens.IconMedium)
                )
                Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
                Text(
                    text = stringResource(R.string.btn_confirm),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }

    // Biometric Authentication Dialog Overlay
    if (state.showFingerprintOverlay) {
        AlertDialog(
            onDismissRequest = { onToggleBiometricOverlay(false) },
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Fingerprint,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(48.dp)
                )
            },
            title = {
                Text(
                    text = stringResource(R.string.label_biometric_title),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            },
            text = {
                Text(
                    text = stringResource(
                        R.string.label_biometric_desc,
                        state.total.formatted,
                        state.selectedContact.name
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onToggleBiometricOverlay(false)
                        onConfirmSend()
                    }
                ) {
                    Text(text = stringResource(R.string.btn_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { onToggleBiometricOverlay(false) }) {
                    Text(text = stringResource(R.string.btn_cancel))
                }
            }
        )
    }
}

@Composable
private fun ReviewDetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    isBold: Boolean = false
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (isBold) MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold) else MaterialTheme.typography.bodyMedium,
            color = if (isBold) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = if (isBold) MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold) else MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = if (isBold) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}

private val sampleContactReview = Contact(
    id = "1",
    name = "Elena Rostova",
    initials = "ER",
    handleOrNumber = "@elena_r"
)

private val sampleReviewState = SendMoneyUiState.Review(
    selectedContact = sampleContactReview,
    amount = Money(5000, "EUR"),
    transferFee = Money(0, "EUR"),
    total = Money(5000, "EUR"),
    note = "Dinner & drinks",
    demoPaymentResultSuccess = true,
    showFingerprintOverlay = false
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendReviewScreenPhonePreview() {
    KuentaTheme {
        SendReviewScreen(
            state = sampleReviewState,
            onUpdateNote = {},
            onChangeDemoResult = {},
            onToggleBiometricOverlay = {},
            onConfirmSend = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendReviewScreenTabletPreview() {
    KuentaTheme {
        SendReviewScreen(
            state = sampleReviewState,
            onUpdateNote = {},
            onChangeDemoResult = {},
            onToggleBiometricOverlay = {},
            onConfirmSend = {}
        )
    }
}
