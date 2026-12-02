package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import com.bitdesal.kuenta.model.Money
import com.bitdesal.kuenta.ui.theme.KuentaTheme
import com.bitdesal.kuenta.ui.theme.customColors

@Composable
fun AmountText(
    money: Money,
    modifier: Modifier = Modifier,
    includeSign: Boolean = true,
    style: TextStyle = MaterialTheme.typography.titleMedium
) {
    val textColor = when {
        money.isPositive -> MaterialTheme.customColors.positiveGreen
        money.isNegative -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    val formattedText = if (includeSign) money.formattedSigned else money.formatted

    Text(
        text = formattedText,
        style = style,
        color = textColor,
        modifier = modifier
    )
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun AmountTextPreview() {
    KuentaTheme {
        AmountText(money = Money(1250, "EUR"))
    }
}
