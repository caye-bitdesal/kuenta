package com.bitdesal.kuenta.ui.screens.send

import android.content.res.Configuration
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun SendResultScreen(
    state: SendMoneyUiState.Result,
    onBackToHome: () -> Unit,
    onViewActivity: () -> Unit,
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
            Spacer(modifier = Modifier.height(Dimens.SpacingExtraLarge))

            // Result Status Icon Badge
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .background(
                        color = if (state.isSuccess) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        },
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (state.isSuccess) Icons.Rounded.CheckCircle else Icons.Rounded.Error,
                    contentDescription = null,
                    tint = if (state.isSuccess) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.error
                    },
                    modifier = Modifier.size(56.dp)
                )
            }

            Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

            // Result Title & Message
            Text(
                text = if (state.isSuccess) {
                    stringResource(R.string.result_success_title)
                } else {
                    stringResource(R.string.result_failed_title)
                },
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

            Text(
                text = state.transactionMessage,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = Dimens.PaddingMedium)
            )

            Spacer(modifier = Modifier.height(Dimens.SpacingLarge))

            // Recipient & Amount Summary Card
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
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        AvatarBadge(
                            initials = state.recipientContact.initials,
                            size = Dimens.AvatarMedium
                        )
                        Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.recipientContact.name,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = state.recipientContact.handleOrNumber,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

                    Text(
                        text = state.sentAmount.formatted,
                        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(Dimens.SpacingMedium))

        // Navigation Actions
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimens.PaddingMedium),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
        ) {
            Button(
                onClick = onBackToHome,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = stringResource(R.string.btn_back_home),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            OutlinedButton(
                onClick = onViewActivity,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = Dimens.TouchTargetMin),
                shape = RoundedCornerShape(Dimens.CornerRadiusMedium)
            ) {
                Text(
                    text = stringResource(R.string.btn_view_activity),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    }
}

private val sampleResultSuccess = SendMoneyUiState.Result(
    recipientContact = Contact(id = "1", name = "Elena Rostova", initials = "ER", handleOrNumber = "@elena_r"),
    sentAmount = Money(5000, "EUR"),
    isSuccess = true,
    transactionMessage = "Ref ID: #TXN-98412 • Sent instantly"
)

private val sampleResultFailed = SendMoneyUiState.Result(
    recipientContact = Contact(id = "1", name = "Elena Rostova", initials = "ER", handleOrNumber = "@elena_r"),
    sentAmount = Money(5000, "EUR"),
    isSuccess = false,
    transactionMessage = "Payment declined by issuing bank. Please try again."
)

@Preview(name = "Success Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Success Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendResultScreenSuccessPhonePreview() {
    KuentaTheme {
        SendResultScreen(
            state = sampleResultSuccess,
            onBackToHome = {},
            onViewActivity = {}
        )
    }
}

@Preview(name = "Failed Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Failed Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendResultScreenFailedPhonePreview() {
    KuentaTheme {
        SendResultScreen(
            state = sampleResultFailed,
            onBackToHome = {},
            onViewActivity = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendResultScreenTabletPreview() {
    KuentaTheme {
        SendResultScreen(
            state = sampleResultSuccess,
            onBackToHome = {},
            onViewActivity = {}
        )
    }
}
