package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.TransactionStatus
import com.bitdesal.kuenta.ui.theme.KuentaTheme
import com.bitdesal.kuenta.ui.theme.customColors

@Composable
fun StatusBadge(
    status: TransactionStatus,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor, icon, labelRes) = when (status) {
        is TransactionStatus.Completed -> Quadruple(
            MaterialTheme.customColors.positiveGreenContainer,
            MaterialTheme.customColors.positiveGreen,
            Icons.Rounded.CheckCircle,
            R.string.status_completed
        )
        is TransactionStatus.Pending -> Quadruple(
            MaterialTheme.customColors.pendingOrangeContainer,
            MaterialTheme.customColors.pendingOrange,
            Icons.Rounded.Schedule,
            R.string.status_pending
        )
        is TransactionStatus.Failed -> Quadruple(
            MaterialTheme.customColors.failedRedContainer,
            MaterialTheme.customColors.failedRed,
            Icons.Rounded.Error,
            R.string.status_failed
        )
    }

    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = stringResource(R.string.content_desc_status),
                tint = textColor,
                modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = stringResource(labelRes),
                style = MaterialTheme.typography.labelSmall,
                color = textColor
            )
        }
    }
}

private data class Quadruple<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun StatusBadgePreview() {
    KuentaTheme {
        Row {
            StatusBadge(status = TransactionStatus.Completed)
            Spacer(modifier = Modifier.width(8.dp))
            StatusBadge(status = TransactionStatus.Pending)
            Spacer(modifier = Modifier.width(8.dp))
            StatusBadge(status = TransactionStatus.Failed("Declined"))
        }
    }
}
