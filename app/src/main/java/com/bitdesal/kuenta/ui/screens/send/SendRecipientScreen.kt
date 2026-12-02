package com.bitdesal.kuenta.ui.screens.send

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Contact
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun SendRecipientScreen(
    state: SendMoneyUiState.RecipientSelection,
    onSelectRecipient: (Contact) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredRecent = state.recentContacts.filter {
        it.name.contains(state.searchQuery, ignoreCase = true) ||
                it.handleOrNumber.contains(state.searchQuery, ignoreCase = true)
    }

    val filteredAll = state.allContacts.filter {
        it.name.contains(state.searchQuery, ignoreCase = true) ||
                it.handleOrNumber.contains(state.searchQuery, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.PaddingMedium)
    ) {
        // Search Bar
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = onSearchQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Dimens.PaddingSmall),
            placeholder = {
                Text(text = stringResource(R.string.hint_search_contacts))
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = stringResource(R.string.btn_search),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            trailingIcon = {
                if (state.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Rounded.Clear,
                            contentDescription = stringResource(R.string.content_desc_clear_search),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
            )
        )

        Spacer(modifier = Modifier.height(Dimens.SpacingSmall))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = Dimens.PaddingExtraLarge),
            verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium)
        ) {
            // Recent Contacts Section
            if (filteredRecent.isNotEmpty()) {
                item(key = "recent_contacts_header") {
                    Text(
                        text = stringResource(R.string.label_recent_contacts),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(vertical = Dimens.PaddingExtraSmall)
                    )
                }

                item(key = "recent_contacts_row") {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium),
                        contentPadding = PaddingValues(vertical = Dimens.PaddingExtraSmall)
                    ) {
                        items(
                            items = filteredRecent,
                            key = { "recent_${it.id}" }
                        ) { contact ->
                            RecentContactItem(
                                contact = contact,
                                onClick = { onSelectRecipient(contact) }
                            )
                        }
                    }
                }
            }

            // All Contacts Section
            item(key = "all_contacts_header") {
                Text(
                    text = stringResource(R.string.label_all_contacts),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = Dimens.PaddingSmall, bottom = Dimens.PaddingExtraSmall)
                )
            }

            items(
                items = filteredAll,
                key = { "all_${it.id}" }
            ) { contact ->
                ContactListItem(
                    contact = contact,
                    onClick = { onSelectRecipient(contact) }
                )
            }
        }
    }
}

@Composable
private fun RecentContactItem(
    contact: Contact,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .defaultMinSize(minWidth = Dimens.TouchTargetMin, minHeight = Dimens.TouchTargetMin)
            .clip(RoundedCornerShape(Dimens.CornerRadiusSmall))
            .clickable(onClick = onClick)
            .padding(Dimens.PaddingExtraSmall)
            .width(72.dp)
    ) {
        AvatarBadge(initials = contact.initials, size = Dimens.AvatarLarge)
        Spacer(modifier = Modifier.height(Dimens.SpacingExtraSmall))
        Text(
            text = contact.name,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ContactListItem(
    contact: Contact,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = Dimens.TouchTargetMin)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(Dimens.CornerRadiusMedium),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.PaddingMedium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AvatarBadge(initials = contact.initials, size = Dimens.AvatarMedium)
            Spacer(modifier = Modifier.width(Dimens.SpacingMedium))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = contact.name,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = contact.handleOrNumber,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun AvatarBadge(
    initials: String,
    size: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        if (initials.isNotBlank()) {
            Text(
                text = initials,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        } else {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = stringResource(R.string.content_desc_avatar),
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(size * 0.5f)
            )
        }
    }
}

private val sampleContacts = listOf(
    Contact(id = "1", name = "Elena Rostova", initials = "ER", handleOrNumber = "@elena_r", isRecent = true),
    Contact(id = "2", name = "Carlos Mendez", initials = "CM", handleOrNumber = "+34 612 345 678", isRecent = true),
    Contact(id = "3", name = "Sofia Chen", initials = "SC", handleOrNumber = "@sofiac", isRecent = true),
    Contact(id = "4", name = "David Gomez", initials = "DG", handleOrNumber = "@david_g", isRecent = false),
    Contact(id = "5", name = "Ana Martinez", initials = "AM", handleOrNumber = "+34 699 888 777", isRecent = false)
)

private val sampleRecipientState = SendMoneyUiState.RecipientSelection(
    recentContacts = sampleContacts.filter { it.isRecent },
    allContacts = sampleContacts,
    searchQuery = ""
)

@Preview(name = "Phone Light", device = Devices.PHONE, showBackground = true)
@Preview(name = "Phone Dark", device = Devices.PHONE, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendRecipientScreenPhonePreview() {
    KuentaTheme {
        SendRecipientScreen(
            state = sampleRecipientState,
            onSelectRecipient = {},
            onSearchQueryChange = {}
        )
    }
}

@Preview(name = "Tablet Light", device = Devices.TABLET, showBackground = true)
@Preview(name = "Tablet Dark", device = Devices.TABLET, uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun SendRecipientScreenTabletPreview() {
    KuentaTheme {
        SendRecipientScreen(
            state = sampleRecipientState,
            onSelectRecipient = {},
            onSearchQueryChange = {}
        )
    }
}
