package com.bitdesal.kuenta.ui.screens.profile

import android.content.res.Configuration
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.ui.components.ErrorState
import com.bitdesal.kuenta.ui.components.SkeletonRow
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onToggleDarkMode: (Boolean) -> Unit,
    onLanguageClick: () -> Unit,
    onLanguageSelect: (String) -> Unit,
    onDismissLanguageDialog: () -> Unit,
    onSecurityClick: () -> Unit,
    onHelpClick: () -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        when (state) {
            is ProfileUiState.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(Dimens.PaddingMedium)
                ) {
                    repeat(4) {
                        SkeletonRow()
                        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))
                    }
                }
            }
            is ProfileUiState.Error -> {
                ErrorState(
                    message = state.message,
                    onRetryClick = {},
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
            is ProfileUiState.Content -> {
                ProfileContent(
                    state = state,
                    onToggleDarkMode = onToggleDarkMode,
                    onLanguageClick = onLanguageClick,
                    onSecurityClick = onSecurityClick,
                    onHelpClick = onHelpClick,
                    onLogoutClick = onLogoutClick,
                    modifier = Modifier.padding(paddingValues)
                )

                if (state.showLanguageDialog) {
                    LanguageSelectionDialog(
                        currentLanguage = state.currentLanguage,
                        onLanguageSelect = onLanguageSelect,
                        onDismiss = onDismissLanguageDialog
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileContent(
    state: ProfileUiState.Content,
    onToggleDarkMode: (Boolean) -> Unit,
    onLanguageClick: () -> Unit,
    onSecurityClick: () -> Unit,
    onHelpClick: () -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(Dimens.PaddingMedium),
        verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
    ) {
        // Screen Title
        Text(
            text = stringResource(R.string.nav_profile),
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )

        // User Info Card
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
                Box(
                    modifier = Modifier
                        .size(Dimens.AvatarLarge)
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = stringResource(R.string.content_desc_avatar),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

                Text(
                    text = state.userName,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = state.userEmail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = state.accountType,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Settings Section Header
        Text(
            text = stringResource(R.string.label_settings),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )

        // Settings List Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            )
        ) {
            Column {
                // Dark Mode Switch
                SettingRowToggle(
                    icon = Icons.Rounded.DarkMode,
                    title = stringResource(R.string.label_dark_mode),
                    checked = state.isDarkMode,
                    onCheckedChange = onToggleDarkMode
                )

                // Language Selector
                SettingRowValue(
                    icon = Icons.Rounded.Language,
                    title = stringResource(R.string.label_language),
                    value = if (state.currentLanguage.equals("es", ignoreCase = true)) "Español" else "English",
                    onClick = onLanguageClick
                )

                // Security & Privacy
                SettingRowNavigation(
                    icon = Icons.Rounded.Security,
                    title = stringResource(R.string.label_security_privacy),
                    onClick = onSecurityClick
                )

                // Help & Support
                SettingRowNavigation(
                    icon = Icons.AutoMirrored.Rounded.HelpOutline,
                    title = stringResource(R.string.label_help_support),
                    onClick = onHelpClick
                )

                // Log Out
                SettingRowNavigation(
                    icon = Icons.AutoMirrored.Rounded.Logout,
                    title = stringResource(R.string.label_log_out),
                    onClick = onLogoutClick,
                    isDestructive = true
                )
            }
        }
    }
}

@Composable
private fun SettingRowToggle(
    icon: ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = Dimens.TouchTargetMin),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(Dimens.IconMedium)
            )
            Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = Modifier.defaultMinSize(minWidth = Dimens.TouchTargetMin, minHeight = Dimens.TouchTargetMin)
            )
        }
    }
}

@Composable
private fun SettingRowValue(
    icon: ImageVector,
    title: String,
    value: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = Dimens.TouchTargetMin),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(Dimens.IconMedium)
            )
            Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SettingRowNavigation(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    isDestructive: Boolean = false
) {
    val contentColor = if (isDestructive) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val iconTint = if (isDestructive) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.primary
    }

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = Dimens.TouchTargetMin),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.PaddingMedium, vertical = Dimens.PaddingSmall),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(Dimens.IconMedium)
            )
            Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = contentColor,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LanguageSelectionDialog(
    currentLanguage: String,
    onLanguageSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = stringResource(R.string.dialog_title_language),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLanguageSelect("en")
                            onDismiss()
                        }
                        .padding(vertical = Dimens.PaddingSmall),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = currentLanguage.equals("en", ignoreCase = true),
                        onClick = {
                            onLanguageSelect("en")
                            onDismiss()
                        }
                    )
                    Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
                    Text(text = "English", style = MaterialTheme.typography.bodyLarge)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLanguageSelect("es")
                            onDismiss()
                        }
                        .padding(vertical = Dimens.PaddingSmall),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = currentLanguage.equals("es", ignoreCase = true),
                        onClick = {
                            onLanguageSelect("es")
                            onDismiss()
                        }
                    )
                    Spacer(modifier = Modifier.width(Dimens.SpacingSmall))
                    Text(text = "Español", style = MaterialTheme.typography.bodyLarge)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = stringResource(R.string.btn_cancel))
            }
        }
    )
}

// Sample Data for Profile Previews
private val sampleProfileContentState = ProfileUiState.Content(
    userName = "Alex Morgan",
    userEmail = "alex.morgan@example.com",
    accountType = "Personal Standard",
    isDarkMode = false,
    currentLanguage = "en",
    showLanguageDialog = false
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ProfileScreenPhonePreview() {
    KuentaTheme {
        ProfileScreen(
            state = sampleProfileContentState,
            onToggleDarkMode = {},
            onLanguageClick = {},
            onLanguageSelect = {},
            onDismissLanguageDialog = {},
            onSecurityClick = {},
            onHelpClick = {},
            onLogoutClick = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun ProfileScreenTabletPreview() {
    KuentaTheme {
        ProfileScreen(
            state = sampleProfileContentState,
            onToggleDarkMode = {},
            onLanguageClick = {},
            onLanguageSelect = {},
            onDismissLanguageDialog = {},
            onSecurityClick = {},
            onHelpClick = {},
            onLogoutClick = {}
        )
    }
}
