package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MenuRepository
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.MenuVariant
import com.example.ui.TastiqUiState
import com.example.ui.components.MenuDishCard
import com.example.ui.theme.CreamText
import com.example.ui.theme.DeepMaroon
import com.example.ui.theme.DeepMaroonDark
import com.example.ui.theme.DeepMaroonElevated
import com.example.ui.theme.EspressoText
import com.example.ui.theme.MutedBrownText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.SoftGoldText
import com.example.ui.theme.WarmCream
import com.example.util.IntentUtils

@Composable
fun HomeScreen(
    uiState: TastiqUiState,
    searchResults: List<MenuItem>,
    getSelectedVariant: (MenuItem) -> MenuVariant,
    getQuantityInCart: (MenuItem, MenuVariant) -> Int,
    onSearchQueryChange: (String) -> Unit,
    onCategoryClick: (MenuCategory) -> Unit,
    onSeeFullMenuClick: () -> Unit,
    onPartyOrdersClick: () -> Unit,
    onSelectVariant: (MenuItem, MenuVariant) -> Unit,
    onAddToCart: (MenuItem, MenuVariant) -> Unit,
    onIncrement: (MenuItem, MenuVariant) -> Unit,
    onDecrement: (MenuItem, MenuVariant) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepMaroon),
        contentPadding = PaddingValues(bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Top Hero Brand Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.5.dp, RoyalGold.copy(alpha = 0.7f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_biryani_1797182418898),
                            contentDescription = "TASTIQ Home Kitchen signature biryani",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(225.dp),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(225.dp)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            DeepMaroonDark.copy(alpha = 0.88f),
                                            DeepMaroon.copy(alpha = 0.68f),
                                            DeepMaroonDark.copy(alpha = 0.94f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = RoyalGold.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.6f))
                            ) {
                                Text(
                                    text = "HOMESTYLE • FRESHLY PREPARED",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = RoyalGoldLight,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            Text(
                                text = MenuRepository.KITCHEN_NAME,
                                style = MaterialTheme.typography.displaySmall,
                                color = RoyalGold,
                                fontWeight = FontWeight.Bold
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = "Location",
                                    tint = RoyalGoldLight,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = MenuRepository.KITCHEN_LOCATION,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = CreamText,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Spacer(modifier = Modifier.height(2.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { IntentUtils.dialKitchen(context) }
                                        .testTag("home_call_button"),
                                    color = RoyalGold,
                                    shape = RoundedCornerShape(12.dp),
                                    shadowElevation = 4.dp
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Call,
                                            contentDescription = "Call Kitchen",
                                            tint = EspressoText,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "Call ${MenuRepository.KITCHEN_PHONE}",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = EspressoText,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Schedule,
                                        contentDescription = null,
                                        tint = SoftGoldText,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "45–60 mins delivery",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SoftGoldText
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Search Bar
        item {
            OutlinedTextField(
                value = uiState.homeSearchQuery,
                onValueChange = onSearchQueryChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("home_search_input"),
                placeholder = {
                    Text(
                        text = "Search biryani, pakodi...",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MutedBrownText
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search dishes",
                        tint = DeepMaroonDark
                    )
                },
                trailingIcon = {
                    if (uiState.homeSearchQuery.isNotEmpty()) {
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
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = WarmCream,
                    unfocusedContainerColor = WarmCream,
                    focusedTextColor = EspressoText,
                    unfocusedTextColor = EspressoText,
                    focusedBorderColor = RoyalGold,
                    unfocusedBorderColor = RoyalGold.copy(alpha = 0.6f),
                    cursorColor = DeepMaroonDark
                )
            )
        }

        // Live Search Results (when user types in Home Search Bar)
        if (uiState.homeSearchQuery.isNotBlank()) {
            item {
                Text(
                    text = "Search Results (${searchResults.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalGold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            if (searchResults.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = DeepMaroonElevated),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No dishes matched \"${uiState.homeSearchQuery}\"",
                                style = MaterialTheme.typography.titleSmall,
                                color = CreamText
                            )
                            Text(
                                text = "Try searching biryani, pakodi, pulao, egg, or chapathi.",
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftGoldText
                            )
                        }
                    }
                }
            } else {
                items(searchResults, key = { "search_${it.id}" }) { dish ->
                    val variant = getSelectedVariant(dish)
                    val qty = getQuantityInCart(dish, variant)
                    MenuDishCard(
                        item = dish,
                        selectedVariant = variant,
                        quantityInCart = qty,
                        onSelectVariant = { onSelectVariant(dish, it) },
                        onAdd = { onAddToCart(dish, variant) },
                        onIncrement = { onIncrement(dish, variant) },
                        onDecrement = { onDecrement(dish, variant) },
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        } else {
            // Categories Horizontal Scroll
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Explore Categories",
                            style = MaterialTheme.typography.headlineSmall,
                            color = RoyalGold
                        )
                        TextButton(onClick = onSeeFullMenuClick) {
                            Text(
                                text = "Full Menu",
                                color = RoyalGoldLight,
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = RoyalGoldLight,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(MenuCategory.entries, key = { it.name }) { category ->
                            CategoryPillCard(
                                category = category,
                                onClick = { onCategoryClick(category) }
                            )
                        }
                    }
                }
            }

            // Best Sellers Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Best Sellers",
                            style = MaterialTheme.typography.headlineSmall,
                            color = RoyalGold
                        )
                        Text(
                            text = "Signature dishes loved across Dharmasagar",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftGoldText
                        )
                    }
                }
            }

            items(MenuRepository.bestSellers, key = { "best_${it.id}" }) { dish ->
                val variant = getSelectedVariant(dish)
                val qty = getQuantityInCart(dish, variant)
                MenuDishCard(
                    item = dish,
                    selectedVariant = variant,
                    quantityInCart = qty,
                    onSelectVariant = { onSelectVariant(dish, it) },
                    onAdd = { onAddToCart(dish, variant) },
                    onIncrement = { onIncrement(dish, variant) },
                    onDecrement = { onDecrement(dish, variant) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Party Orders Promo Banner
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clickable { onPartyOrdersClick() }
                        .testTag("home_party_banner"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = WarmCream),
                    border = BorderStroke(1.5.dp, RoyalGold),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(DeepMaroon),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Celebration,
                                contentDescription = "Party Orders",
                                tint = RoyalGold,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "Party Orders Available!",
                                style = MaterialTheme.typography.titleMedium,
                                color = EspressoText,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Birthdays, family gatherings & events (10–100+ guests).",
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedBrownText
                            )
                        }
                        Button(
                            onClick = onPartyOrdersClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalGold,
                                contentColor = EspressoText
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "Book",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryPillCard(
    category: MenuCategory,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(126.dp)
            .clickable(onClick = onClick)
            .testTag("category_card_${category.name}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCream),
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.55f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(id = MenuRepository.categoryImageRes(category)),
                contentDescription = category.displayName,
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .border(2.dp, RoyalGold, CircleShape),
                contentScale = ContentScale.Crop
            )
            Text(
                text = category.displayName,
                style = MaterialTheme.typography.labelMedium,
                color = EspressoText,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                minLines = 2
            )
        }
    }
}
