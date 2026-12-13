package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.MenuVariant
import com.example.ui.DietaryFilter
import com.example.ui.TastiqUiState
import com.example.ui.components.MenuDishCard
import com.example.ui.theme.CreamText
import com.example.ui.theme.DeepMaroon
import com.example.ui.theme.DeepMaroonDark
import com.example.ui.theme.DeepMaroonElevated
import com.example.ui.theme.EspressoText
import com.example.ui.theme.MutedBrownText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.SoftGoldText
import com.example.ui.theme.WarmCream

@Composable
fun MenuScreen(
    uiState: TastiqUiState,
    filteredItems: List<MenuItem>,
    getSelectedVariant: (MenuItem) -> MenuVariant,
    getQuantityInCart: (MenuItem, MenuVariant) -> Int,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (MenuCategory?) -> Unit,
    onSelectDietaryFilter: (DietaryFilter) -> Unit,
    onSelectVariant: (MenuItem, MenuVariant) -> Unit,
    onAddToCart: (MenuItem, MenuVariant) -> Unit,
    onIncrement: (MenuItem, MenuVariant) -> Unit,
    onDecrement: (MenuItem, MenuVariant) -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackToHome)

    val groupedItems = filteredItems.groupBy { it.category }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DeepMaroon)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Kitchen Menu",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoyalGold
                    )
                    Text(
                        text = "Fresh home-cooked dishes • ${filteredItems.size} items",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftGoldText
                    )
                }
            }

            OutlinedTextField(
                value = uiState.menuSearchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("menu_search_input"),
                placeholder = {
                    Text(
                        text = "Search biryani, pakodi, curries...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedBrownText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search menu",
                        tint = DeepMaroonDark
                    )
                },
                trailingIcon = {
                    if (uiState.menuSearchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Clear,
                                contentDescription = "Clear search",
                                tint = DeepMaroonDark
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = WarmCream,
                    unfocusedContainerColor = WarmCream,
                    focusedTextColor = EspressoText,
                    unfocusedTextColor = EspressoText,
                    focusedBorderColor = RoyalGold,
                    unfocusedBorderColor = RoyalGold.copy(alpha = 0.5f),
                    cursorColor = DeepMaroonDark
                )
            )

            // Dietary filter row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DietaryFilter.entries.forEach { filter ->
                    val selected = uiState.dietaryFilter == filter
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectDietaryFilter(filter) }
                            .testTag("dietary_filter_${filter.name}"),
                        color = if (selected) RoyalGold else DeepMaroonElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            if (selected) RoyalGold else RoyalGold.copy(alpha = 0.4f)
                        )
                    ) {
                        Text(
                            text = filter.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) EspressoText else CreamText,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }
            }
        }

        // Category horizontal filter tabs
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 10.dp)
        ) {
            item {
                val allSelected = uiState.selectedCategory == null
                CategoryFilterChip(
                    label = "All Categories",
                    selected = allSelected,
                    onClick = { onSelectCategory(null) },
                    testTag = "menu_cat_ALL"
                )
            }
            items(MenuCategory.entries, key = { it.name }) { category ->
                CategoryFilterChip(
                    label = category.displayName,
                    selected = uiState.selectedCategory == category,
                    onClick = { onSelectCategory(category) },
                    testTag = "menu_cat_${category.name}"
                )
            }
        }

        if (filteredItems.isEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = DeepMaroonElevated),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "No matching dishes found",
                        style = MaterialTheme.typography.titleMedium,
                        color = RoyalGold
                    )
                    Text(
                        text = "Clear your filters or search to view our full home kitchen menu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = CreamText
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 104.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MenuCategory.entries.forEach { category ->
                    val dishes = groupedItems[category].orEmpty()
                    if (dishes.isNotEmpty()) {
                        item(key = "header_${category.name}") {
                            Column(
                                modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
                            ) {
                                Text(
                                    text = category.displayName,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = RoyalGold
                                )
                                Text(
                                    text = category.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SoftGoldText
                                )
                            }
                        }

                        items(dishes, key = { it.id }) { dish ->
                            val variant = getSelectedVariant(dish)
                            val qty = getQuantityInCart(dish, variant)
                            MenuDishCard(
                                item = dish,
                                selectedVariant = variant,
                                quantityInCart = qty,
                                onSelectVariant = { onSelectVariant(dish, it) },
                                onAdd = { onAddToCart(dish, variant) },
                                onIncrement = { onIncrement(dish, variant) },
                                onDecrement = { onDecrement(dish, variant) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = if (selected) WarmCream else DeepMaroonElevated,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (selected) RoyalGold else RoyalGold.copy(alpha = 0.35f)
        )
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) EspressoText else SoftGoldText,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
