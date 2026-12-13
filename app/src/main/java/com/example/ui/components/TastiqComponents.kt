package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.DietaryType
import com.example.model.MenuItem
import com.example.model.MenuVariant
import com.example.ui.theme.DeepMaroonDark
import com.example.ui.theme.EspressoText
import com.example.ui.theme.MutedBrownText
import com.example.ui.theme.NonVegRed
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.VegGreen
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmCreamSoft

@Composable
fun DietaryBadge(
    dietaryType: DietaryType,
    modifier: Modifier = Modifier,
    showLabel: Boolean = false
) {
    val badgeColor = if (dietaryType == DietaryType.VEG) VegGreen else NonVegRed
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .border(1.5.dp, badgeColor, RoundedCornerShape(3.dp))
                .background(Color.White, RoundedCornerShape(3.dp)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(badgeColor)
            )
        }
        if (showLabel) {
            Text(
                text = dietaryType.label,
                style = MaterialTheme.typography.labelSmall,
                color = badgeColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BestSellerTag(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = RoyalGold.copy(alpha = 0.22f),
        shape = RoundedCornerShape(6.dp),
        border = BorderStroke(1.dp, RoyalGoldDark.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = RoyalGoldDark,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = "Best Seller",
                style = MaterialTheme.typography.labelSmall,
                color = EspressoText,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun QuantityAddControl(
    quantity: Int,
    onAdd: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    testTagPrefix: String,
    modifier: Modifier = Modifier,
    minHeight: Dp = 40.dp
) {
    if (quantity <= 0) {
        Button(
            onClick = onAdd,
            modifier = modifier
                .height(minHeight)
                .testTag("${testTagPrefix}_add"),
            colors = ButtonDefaults.buttonColors(
                containerColor = RoyalGold,
                contentColor = EspressoText
            ),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "ADD",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.ExtraBold
            )
        }
    } else {
        Surface(
            modifier = modifier.height(minHeight),
            color = RoyalGold,
            shape = RoundedCornerShape(10.dp),
            shadowElevation = 2.dp
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 36.dp, height = minHeight)
                        .clickable(onClick = onDecrement)
                        .testTag("${testTagPrefix}_dec"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Decrease quantity",
                        tint = EspressoText,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = quantity.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = EspressoText,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Box(
                    modifier = Modifier
                        .size(width = 36.dp, height = minHeight)
                        .clickable(onClick = onIncrement)
                        .testTag("${testTagPrefix}_inc"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Increase quantity",
                        tint = EspressoText,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MenuDishCard(
    item: MenuItem,
    selectedVariant: MenuVariant,
    quantityInCart: Int,
    onSelectVariant: (MenuVariant) -> Unit,
    onAdd: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("menu_item_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCream),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DietaryBadge(dietaryType = item.dietaryType, showLabel = true)
                        if (item.isBestSeller) {
                            BestSellerTag()
                        }
                    }

                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoText,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "₹${selectedVariant.price}",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepMaroonDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        if (item.unitSuffix != null) {
                            Text(
                                text = item.unitSuffix,
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedBrownText
                            )
                        } else if (item.hasMultipleVariants) {
                            Text(
                                text = "• ${selectedVariant.label}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MutedBrownText
                            )
                        }
                    }

                    Text(
                        text = item.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedBrownText,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Box(
                    modifier = Modifier.width(114.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = item.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(104.dp)
                            .padding(bottom = 14.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .border(1.dp, RoyalGold.copy(alpha = 0.45f), RoundedCornerShape(14.dp)),
                        contentScale = ContentScale.Crop
                    )
                    QuantityAddControl(
                        quantity = quantityInCart,
                        onAdd = onAdd,
                        onIncrement = onIncrement,
                        onDecrement = onDecrement,
                        testTagPrefix = "dish_${item.id}",
                        minHeight = 36.dp
                    )
                }
            }

            if (item.hasMultipleVariants) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.variants.forEach { variant ->
                        val isSelected = variant.id == selectedVariant.id
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .clickable { onSelectVariant(variant) }
                                .testTag("variant_${variant.id}"),
                            color = if (isSelected) DeepMaroonDark else WarmCreamSoft,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isSelected) RoyalGold else RoyalGold.copy(alpha = 0.35f)
                            )
                        ) {
                            Text(
                                text = "${variant.label} ₹${variant.price}",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) RoyalGold else EspressoText,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
