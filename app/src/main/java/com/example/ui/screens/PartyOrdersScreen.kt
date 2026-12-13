package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.MenuRepository
import com.example.model.PartyOccasion
import com.example.model.PartyPackOption
import com.example.ui.TastiqUiState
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
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WarmCreamSoft
import com.example.ui.theme.WhatsAppEmerald
import com.example.util.IntentUtils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartyOrdersScreen(
    uiState: TastiqUiState,
    onSelectOccasion: (PartyOccasion) -> Unit,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onDateSelected: (String) -> Unit,
    onSelectPersons: (Int) -> Unit,
    onUpdatePackQuantity: (PartyPackOption, Int) -> Unit,
    onNotesChange: (String) -> Unit,
    onValidateAndBuildMessage: () -> String?,
    onBackToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBackToHome)
    val context = LocalContext.current
    var showDatePicker by remember { mutableStateOf(false) }

    val groupedPacks = remember {
        MenuRepository.partyBiryaniPacks.groupBy { it.title }
    }

    if (showDatePicker) {
        val todayUtcMidnight = remember {
            val cal = java.util.Calendar.getInstance(TimeZone.getTimeZone("UTC"))
            cal.set(java.util.Calendar.HOUR_OF_DAY, 0)
            cal.set(java.util.Calendar.MINUTE, 0)
            cal.set(java.util.Calendar.SECOND, 0)
            cal.set(java.util.Calendar.MILLISECOND, 0)
            cal.timeInMillis
        }
        val datePickerState = rememberDatePickerState(
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis >= todayUtcMidnight
                }
            }
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                            formatter.timeZone = TimeZone.getTimeZone("UTC")
                            onDateSelected(formatter.format(Date(millis)))
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Confirm", color = RoyalGold, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancel", color = CreamText)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(DeepMaroon),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = DeepMaroonElevated),
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = RoyalGold,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Celebration,
                                contentDescription = "Party Orders",
                                tint = EspressoText,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Party Orders Available!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = RoyalGold
                        )
                        Text(
                            text = "Bulk Biryani & Home-Style Catering • ${MenuRepository.KITCHEN_LOCATION}",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftGoldText
                        )
                    }
                }
            }
        }

        // Advance order notice for Party Orders only
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("party_advance_notice"),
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
                        contentDescription = "Advance Order Notice",
                        tint = RoyalGold,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Please place order at least 5-6 hours in advance",
                        style = MaterialTheme.typography.titleSmall,
                        color = CreamText,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // Occasion Selector
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Select Occasion",
                    style = MaterialTheme.typography.titleLarge,
                    color = RoyalGold
                )
                val occasions = PartyOccasion.entries
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    for (rowIndex in occasions.indices step 2) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            for (colOffset in 0..1) {
                                val occasion = occasions[rowIndex + colOffset]
                                val selected = uiState.partyOccasion == occasion
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onSelectOccasion(occasion) }
                                        .testTag("occasion_${occasion.name}"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (selected) RoyalGold else WarmCream
                                    ),
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (selected) RoyalGoldLight else RoyalGold.copy(alpha = 0.4f)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Text(
                                            text = occasion.displayName,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = EspressoText,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = occasion.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (selected) DeepMaroonDark else MutedBrownText
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Customer & Event Form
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
                        text = "Event & Contact Details",
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoText,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value = uiState.partyName,
                        onValueChange = onNameChange,
                        label = { Text("Your Name") },
                        leadingIcon = {
                            Icon(Icons.Filled.Person, contentDescription = null, tint = DeepMaroonDark)
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("party_name_input"),
                        colors = creamTextFieldColors()
                    )

                    OutlinedTextField(
                        value = uiState.partyPhone,
                        onValueChange = onPhoneChange,
                        label = { Text("Phone Number") },
                        leadingIcon = {
                            Icon(Icons.Filled.Phone, contentDescription = null, tint = DeepMaroonDark)
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("party_phone_input"),
                        colors = creamTextFieldColors()
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePicker = true }
                            .testTag("party_date_picker_trigger")
                    ) {
                        OutlinedTextField(
                            value = uiState.partyDate,
                            onValueChange = {},
                            readOnly = true,
                            enabled = false,
                            label = { Text("Event Date") },
                            placeholder = { Text("Tap to select event date") },
                            leadingIcon = {
                                Icon(
                                    Icons.Filled.CalendarMonth,
                                    contentDescription = "Select Date",
                                    tint = DeepMaroonDark
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                disabledContainerColor = WarmCreamSoft,
                                disabledTextColor = EspressoText,
                                disabledBorderColor = RoyalGoldDark,
                                disabledLabelColor = MutedBrownText,
                                disabledPlaceholderColor = MutedBrownText,
                                disabledLeadingIconColor = DeepMaroonDark
                            )
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Groups,
                            contentDescription = null,
                            tint = DeepMaroonDark,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Number of Persons",
                            style = MaterialTheme.typography.titleSmall,
                            color = EspressoText,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(10, 20, 50, 100).forEach { count ->
                            val selected = uiState.partyPersons == count
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onSelectPersons(count) }
                                    .testTag("party_persons_$count"),
                                color = if (selected) DeepMaroonDark else WarmCreamSoft,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) RoyalGold else RoyalGoldDark.copy(alpha = 0.4f)
                                )
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$count",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) RoyalGold else EspressoText,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Select Menu from Biryani Packs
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
                    Column {
                        Text(
                            text = "Select Menu from Biryani Packs",
                            style = MaterialTheme.typography.titleMedium,
                            color = EspressoText,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Tap + to add Handi, Couple, Family or Jumbo packs for ${uiState.partyPersons} guests",
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedBrownText
                        )
                    }

                    groupedPacks.forEach { (biryaniTitle, packs) ->
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = biryaniTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepMaroonDark,
                                fontWeight = FontWeight.Bold
                            )
                            packs.forEach { pack ->
                                val qty = uiState.partyPackQuantities[pack.id] ?: 0
                                PartyPackRow(
                                    pack = pack,
                                    quantity = qty,
                                    onIncrement = { onUpdatePackQuantity(pack, 1) },
                                    onDecrement = { onUpdatePackQuantity(pack, -1) }
                                )
                            }
                            HorizontalDivider(color = RoyalGold.copy(alpha = 0.25f))
                        }
                    }

                    OutlinedTextField(
                        value = uiState.partyNotes,
                        onValueChange = onNotesChange,
                        label = { Text("Add Starters / Custom Notes (Optional)") },
                        placeholder = { Text("e.g., Add Kaju Chicken Pakodi, Raita, or spice preference") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        colors = creamTextFieldColors()
                    )
                }
            }
        }

        // Error message if any
        if (uiState.partyError != null) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = NonVegRed.copy(alpha = 0.18f)),
                    border = BorderStroke(1.dp, NonVegRed),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = uiState.partyError,
                        style = MaterialTheme.typography.bodyMedium,
                        color = CreamText,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        // Summary + Book Party Order Button
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = DeepMaroonElevated),
                border = BorderStroke(1.dp, RoyalGold)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${uiState.totalPartyPackCount} Biryani Pack(s) Selected",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftGoldText
                            )
                            Text(
                                text = "Estimated Total: ₹${uiState.partyPacksTotal}",
                                style = MaterialTheme.typography.titleLarge,
                                color = RoyalGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Button(
                        onClick = {
                            val message = onValidateAndBuildMessage()
                            if (message != null) {
                                IntentUtils.openWhatsAppOrder(context, message)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("book_party_order_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalGold,
                            contentColor = EspressoText
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Send,
                            contentDescription = null,
                            tint = WhatsAppEmerald,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Book Party Order • WhatsApp ${MenuRepository.KITCHEN_PHONE}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PartyPackRow(
    pack: PartyPackOption,
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (quantity > 0) RoyalGold.copy(alpha = 0.16f) else WarmCreamSoft,
        border = BorderStroke(
            1.dp,
            if (quantity > 0) RoyalGoldDark else RoyalGold.copy(alpha = 0.25f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${pack.packName} • ₹${pack.price}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = EspressoText,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = pack.servesRange,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedBrownText
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(enabled = quantity > 0, onClick = onDecrement)
                        .testTag("party_pack_dec_${pack.id}"),
                    color = if (quantity > 0) RoyalGold else WarmCream,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, RoyalGoldDark.copy(alpha = 0.4f))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Remove,
                            contentDescription = "Decrease ${pack.packName}",
                            tint = if (quantity > 0) EspressoText else MutedBrownText,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Text(
                    text = quantity.toString(),
                    style = MaterialTheme.typography.titleSmall,
                    color = EspressoText,
                    fontWeight = FontWeight.Bold
                )

                Surface(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onIncrement)
                        .testTag("party_pack_inc_${pack.id}"),
                    color = RoyalGold,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Increase ${pack.packName}",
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
private fun creamTextFieldColors() = OutlinedTextFieldDefaults.colors(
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
