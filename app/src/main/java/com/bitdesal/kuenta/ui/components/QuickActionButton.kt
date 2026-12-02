package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AddCard
import androidx.compose.material.icons.rounded.RequestPage
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun QuickActionButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Column(
        modifier = modifier.defaultMinSize(minWidth = Dimens.TouchTargetMin, minHeight = Dimens.TouchTargetMin),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            onClick = onClick,
            enabled = enabled,
            shape = CircleShape,
            color = containerColor,
            contentColor = contentColor,
            modifier = Modifier.size(56.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = stringResource(R.string.content_desc_quick_action, label),
                modifier = Modifier
                    .size(Dimens.IconMedium)
                    .defaultMinSize(minWidth = Dimens.TouchTargetMin, minHeight = Dimens.TouchTargetMin)
            )
        }

        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun QuickActionButtonPreview() {
    KuentaTheme {
        Row {
            QuickActionButton(
                icon = Icons.AutoMirrored.Rounded.Send,
                label = stringResource(R.string.action_send),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(16.dp))
            QuickActionButton(
                icon = Icons.Rounded.RequestPage,
                label = stringResource(R.string.action_request),
                onClick = {}
            )
            Spacer(modifier = Modifier.height(16.dp))
            QuickActionButton(
                icon = Icons.Rounded.AddCard,
                label = stringResource(R.string.action_top_up),
                onClick = {}
            )
        }
    }
}
