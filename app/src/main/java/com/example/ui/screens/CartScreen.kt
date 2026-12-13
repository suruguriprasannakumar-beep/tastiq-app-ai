package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.MenuRepository
import com.example.model.CartItem
import com.example.ui.TastiqUiState
import com.example.ui.components.DietaryBadge
import com.example.ui.theme.CreamText
import com.example.ui.theme.DeepMaroon
import com.example.ui.theme.DeepMaroonDark
import com.example.ui.theme.DeepMaroonElevated
import com.example.ui.theme.EspressoText
import com.example.ui.theme.MutedBrownText
import com.example.ui.theme.NonVegRed
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldDark
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.SoftGoldText
import com.example.ui.theme.VegGreen
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmCreamSoft
import com.example.ui.theme.WhatsAppEmerald
import com.example.util.IntentUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    uiState: TastiqUiState,
    onUpdateQuantity: (String, Int) -> Unit,
    onClearCart: () -> Unit,
    onAddressChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onProceedToPay: () -> Unit,
    onDismissPaymentSheet: () -> Unit,
    buildWhatsAppMessage: () -> String,
    onBrowseMenuClick: () -> Unit,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackToHome)
    val context = LocalContext.current

    if (uiState.showPaymentSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = onDismissPaymentSheet,
            sheetState = sheetState,
            containerColor = WarmCream,
            contentColor = EspressoText
        ) {
            PaymentAndOrderSheet(
                totalAmount = uiState.cartSubtotal,
                deliveryAddress = uiState.deliveryAddress,
                customerPhone = uiState.customerPhone,
                onPayViaUpi = {
                    IntentUtils.openUpiPayment(
                        context = context,
                        amount = uiState.cartSubtotal,
                        note = "TASTIQ Home Kitchen Order"
                    )
                },
                onCopyNumber = {
                    IntentUtils.copyToClipboard(
                        context = context,
                        label = "TASTIQ UPI Number",
                        text = MenuRepository.KITCHEN_PHONE
                    )
                    Toast.makeText(
                        context,
                        "UPI Number ${MenuRepository.KITCHEN_PHONE} copied!",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onWhatsAppOrder = {
                    val message = buildWhatsAppMessage()
                    IntentUtils.openWhatsAppOrder(context, message)
                },
                onClearAfterOrder = onClearCart
            )
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepMaroon),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Your Cart",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RoyalGold
                    )
                    Text(
                        text = "${MenuRepository.KITCHEN_NAME} • ${MenuRepository.KITCHEN_LOCATION}",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftGoldText
                    )
                }
                if (uiState.cartItems.isNotEmpty()) {
                    TextButton(onClick = onClearCart) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = "Clear cart",
                            tint = RoyalGoldLight,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Clear", color = RoyalGoldLight)
                    }
                }
            }
        }

        // Freshly prepared delivery notice banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = DeepMaroonElevated),
                border = BorderStroke(1.2.dp, RoyalGold)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Schedule,
                        contentDescription = "Delivery Estimate",
                        tint = RoyalGold,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Freshly prepared - Delivery in 45-60 mins in Dharmasagar",
                        style = MaterialTheme.typography.titleSmall,
                        color = CreamText,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        if (uiState.cartItems.isEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = WarmCream),
                    border = BorderStroke(1.dp, RoyalGold)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(DeepMaroon),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ShoppingBag,
                                contentDescription = "Empty Cart",
                                tint = RoyalGold,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                        Text(
                            text = "Your cart is empty",
                            style = MaterialTheme.typography.titleLarge,
                            color = EspressoText,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Explore our freshly prepared Biryanis, Chicken Pakodi, Combos, and homestyle curries.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedBrownText,
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = onBrowseMenuClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalGold,
                                contentColor = EspressoText
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .height(48.dp)
                                .testTag("cart_browse_menu_button")
                        ) {
                            Icon(Icons.Filled.RestaurantMenu, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Browse Menu", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else {
            // Cart items
            items(uiState.cartItems, key = { it.key }) { cartItem ->
                CartItemRowCard(
                    cartItem = cartItem,
                    onIncrement = { onUpdateQuantity(cartItem.key, 1) },
                    onDecrement = { onUpdateQuantity(cartItem.key, -1) }
                )
            }

            // Delivery Address & Phone Form
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = WarmCream),
                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Delivery Details",
                            style = MaterialTheme.typography.titleMedium,
                            color = EspressoText,
                            fontWeight = FontWeight.Bold
                        )

                        OutlinedTextField(
                            value = uiState.deliveryAddress,
                            onValueChange = onAddressChange,
                            label = { Text("Delivery Address") },
                            placeholder = { Text("House No., Street, Landmark, Dharmasagar") },
                            leadingIcon = {
                                Icon(Icons.Filled.Home, contentDescription = null, tint = DeepMaroonDark)
                            },
                            isError = uiState.cartAddressError != null,
                            supportingText = uiState.cartAddressError?.let { error ->
                                { Text(error, color = NonVegRed) }
                            },
                            minLines = 2,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cart_address_input"),
                            colors = cartTextFieldColors()
                        )

                        OutlinedTextField(
                            value = uiState.customerPhone,
                            onValueChange = onPhoneChange,
                            label = { Text("Phone Number") },
                            placeholder = { Text("10-digit mobile number") },
                            leadingIcon = {
                                Icon(Icons.Filled.Phone, contentDescription = null, tint = DeepMaroonDark)
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            isError = uiState.cartPhoneError != null,
                            supportingText = uiState.cartPhoneError?.let { error ->
                                { Text(error, color = NonVegRed) }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cart_phone_input"),
                            colors = cartTextFieldColors()
                        )
                    }
                }
            }

            // Bill Summary
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = WarmCream),
                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Bill Details",
                            style = MaterialTheme.typography.titleMedium,
                            color = EspressoText,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Item Total (${uiState.totalCartCount} items)", color = MutedBrownText, style = MaterialTheme.typography.bodyMedium)
                            Text("₹${uiState.cartSubtotal}", color = EspressoText, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Home Kitchen Packaging", color = MutedBrownText, style = MaterialTheme.typography.bodyMedium)
                            Text("FREE", color = VegGreen, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                        HorizontalDivider(color = RoyalGold.copy(alpha = 0.35f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("To Pay", color = EspressoText, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("₹${uiState.cartSubtotal}", color = DeepMaroonDark, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }

            // Proceed to Pay Button
            item {
                Button(
                    onClick = onProceedToPay,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("proceed_to_pay_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RoyalGold,
                        contentColor = EspressoText
                    ),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AccountBalanceWallet,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Proceed to Pay • ₹${uiState.cartSubtotal}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}

@Composable
private fun CartItemRowCard(
    cartItem: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_item_${cartItem.key}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WarmCream),
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = cartItem.menuItem.imageRes),
                contentDescription = cartItem.menuItem.name,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    DietaryBadge(dietaryType = cartItem.menuItem.dietaryType)
                    Text(
                        text = cartItem.menuItem.name,
                        style = MaterialTheme.typography.titleSmall,
                        color = EspressoText,
                        fontWeight = FontWeight.Bold
                    )
                }
                val portionText = if (cartItem.menuItem.hasMultipleVariants) {
                    "${cartItem.variant.label} • ₹${cartItem.variant.price} each"
                } else {
                    "₹${cartItem.variant.price}${cartItem.menuItem.unitSuffix?.let { " $it" } ?: ""}"
                }
                Text(
                    text = portionText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedBrownText
                )
                Text(
                    text = "₹${cartItem.lineTotal}",
                    style = MaterialTheme.typography.titleSmall,
                    color = DeepMaroonDark,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Surface(
                color = RoyalGold,
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clickable(onClick = onDecrement)
                            .testTag("cart_dec_${cartItem.key}"),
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
                        text = cartItem.quantity.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        color = EspressoText,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clickable(onClick = onIncrement)
                            .testTag("cart_inc_${cartItem.key}"),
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
}

@Composable
private fun PaymentAndOrderSheet(
    totalAmount: Int,
    deliveryAddress: String,
    customerPhone: String,
    onPayViaUpi: () -> Unit,
    onCopyNumber: () -> Unit,
    onWhatsAppOrder: () -> Unit,
    onClearAfterOrder: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "UPI Payment & WhatsApp Order",
            style = MaterialTheme.typography.headlineSmall,
            color = EspressoText,
            fontWeight = FontWeight.Bold
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = DeepMaroon),
            border = BorderStroke(1.dp, RoyalGold)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "STEP 1 • PAY VIA UPI",
                    style = MaterialTheme.typography.labelSmall,
                    color = RoyalGoldLight,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Pay to ${MenuRepository.KITCHEN_PHONE}",
                            style = MaterialTheme.typography.titleMedium,
                            color = CreamText,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "PhonePe / Google Pay / Paytm",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftGoldText
                        )
                    }
                    Text(
                        text = "₹$totalAmount",
                        style = MaterialTheme.typography.headlineSmall,
                        color = RoyalGold,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onPayViaUpi,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("pay_upi_app_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalGold,
                            contentColor = EspressoText
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Pay via UPI", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onCopyNumber,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("copy_upi_button"),
                        border = BorderStroke(1.dp, RoyalGold),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = RoyalGoldLight),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = "Copy UPI number", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy")
                    }
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = WarmCreamSoft),
            border = BorderStroke(1.dp, RoyalGoldDark.copy(alpha = 0.4f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Delivering to: $deliveryAddress",
                    style = MaterialTheme.typography.bodySmall,
                    color = EspressoText,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Contact: $customerPhone",
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedBrownText
                )
            }
        }

        Button(
            onClick = onWhatsAppOrder,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("whatsapp_order_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = WhatsAppEmerald,
                contentColor = CreamText
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "WhatsApp Order (${MenuRepository.KITCHEN_PHONE})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        TextButton(
            onClick = onClearAfterOrder,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = "Order Placed? Clear Cart",
                color = MutedBrownText,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun cartTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = WarmCreamSoft,
    unfocusedContainerColor = WarmCreamSoft,
    focusedTextColor = EspressoText,
    unfocusedTextColor = EspressoText,
    focusedBorderColor = DeepMaroonDark,
    unfocusedBorderColor = RoyalGoldDark.copy(alpha = 0.55f),
    focusedLabelColor = DeepMaroonDark,
    unfocusedLabelColor = MutedBrownText,
    cursorColor = DeepMaroonDark
)
