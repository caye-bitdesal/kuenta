package com.bitdesal.kuenta.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.bitdesal.kuenta.R
import com.bitdesal.kuenta.model.Category
import com.bitdesal.kuenta.ui.theme.Dimens
import com.bitdesal.kuenta.ui.theme.KuentaTheme

@Composable
fun FilterChipRow(
    selectedCategory: Category?,
    onCategorySelected: (Category?) -> Unit,
    modifier: Modifier = Modifier,
    categories: List<Category> = Category.entries
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = Dimens.PaddingMedium),
        horizontalArrangement = Arrangement.spacedBy(Dimens.SpacingSmall)
    ) {
        // "All" chip
        item(key = "all") {
            val isSelected = selectedCategory == null
            FilterChip(
                selected = isSelected,
                onClick = { onCategorySelected(null) },
                label = { Text(text = stringResource(R.string.btn_all)) },
                modifier = Modifier.defaultMinSize(minHeight = Dimens.TouchTargetMin),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }

        // Category chips
        items(
            items = categories,
            key = { it.name }
        ) { category ->
            val isSelected = selectedCategory == category
            FilterChip(
                selected = isSelected,
                onClick = { onCategorySelected(category) },
                label = { Text(text = getCategoryLabel(category)) },
                modifier = Modifier.defaultMinSize(minHeight = Dimens.TouchTargetMin),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun FilterChipRowPreview() {
    KuentaTheme {
        FilterChipRow(
            selectedCategory = Category.Food,
            onCategorySelected = {}
        )
    }
}
