package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CustomerPreferences
import com.example.data.MenuRepository
import com.example.model.CartItem
import com.example.model.DietaryType
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.MenuVariant
import com.example.model.PartyOccasion
import com.example.model.PartyPackOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class DietaryFilter(val label: String) {
    ALL("All"),
    VEG("Veg Only"),
    NON_VEG("Non-Veg")
}

data class TastiqUiState(
    val homeSearchQuery: String = "",
    val menuSearchQuery: String = "",
    val selectedCategory: MenuCategory? = null,
    val dietaryFilter: DietaryFilter = DietaryFilter.ALL,
    val selectedVariants: Map<String, String> = emptyMap(),
    val cartItems: List<CartItem> = emptyList(),
    val deliveryAddress: String = "",
    val customerPhone: String = "",
    val cartAddressError: String? = null,
    val cartPhoneError: String? = null,
    val showPaymentSheet: Boolean = false,
    // Party Order State
    val partyOccasion: PartyOccasion = PartyOccasion.BIRTHDAY,
    val partyName: String = "",
    val partyPhone: String = "",
    val partyDate: String = "",
    val partyPersons: Int = 20,
    val partyPackQuantities: Map<String, Int> = mapOf("p_cdb_jumbo" to 2),
    val partyNotes: String = "",
    val partyError: String? = null
) {
    val totalCartCount: Int get() = cartItems.sumOf { it.quantity }
    val cartSubtotal: Int get() = cartItems.sumOf { it.lineTotal }
    val partyPacksTotal: Int
        get() = MenuRepository.partyBiryaniPacks.sumOf { pack ->
            pack.price * (partyPackQuantities[pack.id] ?: 0)
        }
    val totalPartyPackCount: Int get() = partyPackQuantities.values.sum()
}

class TastiqViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = CustomerPreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(TastiqUiState())
    val uiState: StateFlow<TastiqUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.customerDetailsFlow.collect { saved ->
                _uiState.update { current ->
                    current.copy(
                        deliveryAddress = current.deliveryAddress.ifBlank { saved.address },
                        customerPhone = current.customerPhone.ifBlank { saved.phone },
                        partyName = current.partyName.ifBlank { saved.name },
                        partyPhone = current.partyPhone.ifBlank { saved.phone }
                    )
                }
            }
        }
    }

    fun onHomeSearchChanged(query: String) {
        _uiState.update { it.copy(homeSearchQuery = query) }
    }

    fun onMenuSearchChanged(query: String) {
        _uiState.update { it.copy(menuSearchQuery = query) }
    }

    fun selectCategory(category: MenuCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectDietaryFilter(filter: DietaryFilter) {
        _uiState.update { it.copy(dietaryFilter = filter) }
    }

    fun selectVariant(menuItemId: String, variantId: String) {
        _uiState.update { state ->
            state.copy(selectedVariants = state.selectedVariants + (menuItemId to variantId))
        }
    }

    fun getSelectedVariant(item: MenuItem): MenuVariant {
        val selectedId = _uiState.value.selectedVariants[item.id]
        return item.variants.find { it.id == selectedId } ?: item.defaultVariant
    }

    fun getQuantityInCart(item: MenuItem, variant: MenuVariant): Int {
        val key = "${item.id}__${variant.id}"
        return _uiState.value.cartItems.find { it.key == key }?.quantity ?: 0
    }

    fun addToCart(item: MenuItem, variant: MenuVariant) {
        _uiState.update { state ->
            val key = "${item.id}__${variant.id}"
            val existing = state.cartItems.find { it.key == key }
            val updatedList = if (existing != null) {
                state.cartItems.map {
                    if (it.key == key) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                state.cartItems + CartItem(menuItem = item, variant = variant, quantity = 1)
            }
            state.copy(cartItems = updatedList)
        }
    }

    fun decrementFromCart(item: MenuItem, variant: MenuVariant) {
        val key = "${item.id}__${variant.id}"
        updateCartItemQuantity(key, delta = -1)
    }

    fun updateCartItemQuantity(key: String, delta: Int) {
        _uiState.update { state ->
            val updated = state.cartItems.mapNotNull { item ->
                if (item.key == key) {
                    val newQty = item.quantity + delta
                    if (newQty > 0) item.copy(quantity = newQty) else null
                } else {
                    item
                }
            }
            state.copy(cartItems = updated)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList(), showPaymentSheet = false) }
    }

    fun onDeliveryAddressChanged(address: String) {
        _uiState.update { it.copy(deliveryAddress = address, cartAddressError = null) }
        viewModelScope.launch { prefs.saveDetails(address = address) }
    }

    fun onCustomerPhoneChanged(phone: String) {
        val digitsOnly = phone.filter { it.isDigit() }.take(10)
        _uiState.update { it.copy(customerPhone = digitsOnly, cartPhoneError = null) }
        viewModelScope.launch { prefs.saveDetails(phone = digitsOnly) }
    }

    fun proceedToPay(): Boolean {
        val state = _uiState.value
        val addressValid = state.deliveryAddress.trim().length >= 5
        val phoneValid = state.customerPhone.trim().length == 10
        if (!addressValid || !phoneValid) {
            _uiState.update {
                it.copy(
                    cartAddressError = if (!addressValid) "Please enter your delivery address (house no. / landmark)" else null,
                    cartPhoneError = if (!phoneValid) "Please enter a valid 10-digit mobile number" else null
                )
            }
            return false
        }
        _uiState.update { it.copy(showPaymentSheet = true) }
        return true
    }

    fun dismissPaymentSheet() {
        _uiState.update { it.copy(showPaymentSheet = false) }
    }

    fun buildCartWhatsAppMessage(): String {
        val state = _uiState.value
        val builder = StringBuilder()
        builder.appendLine("🍽️ *NEW ORDER — ${MenuRepository.KITCHEN_NAME}*")
        builder.appendLine("📍 ${MenuRepository.KITCHEN_LOCATION}")
        builder.appendLine()
        builder.appendLine("*Order Items:*")
        state.cartItems.forEachIndexed { index, cartItem ->
            val variantSuffix = if (cartItem.menuItem.hasMultipleVariants) {
                " (${cartItem.variant.label})"
            } else if (cartItem.menuItem.unitSuffix != null) {
                " (${cartItem.menuItem.unitSuffix})"
            } else {
                ""
            }
            builder.appendLine(
                "${index + 1}. ${cartItem.menuItem.name}$variantSuffix × ${cartItem.quantity} = ₹${cartItem.lineTotal}"
            )
        }
        builder.appendLine()
        builder.appendLine("💰 *Total Amount: ₹${state.cartSubtotal}*")
        builder.appendLine("💳 UPI Pay To: ${MenuRepository.KITCHEN_PHONE}")
        builder.appendLine()
        builder.appendLine("🏠 *Delivery Address:* ${state.deliveryAddress.trim()}")
        builder.appendLine("📞 *Customer Phone:* ${state.customerPhone.trim()}")
        builder.appendLine("🛵 *Delivery:* Freshly prepared - Delivery in 45-60 mins in Dharmasagar")
        return builder.toString().trim()
    }

    // Party Order Methods
    fun selectPartyOccasion(occasion: PartyOccasion) {
        _uiState.update { it.copy(partyOccasion = occasion, partyError = null) }
    }

    fun onPartyNameChanged(name: String) {
        _uiState.update { it.copy(partyName = name, partyError = null) }
        viewModelScope.launch { prefs.saveDetails(name = name) }
    }

    fun onPartyPhoneChanged(phone: String) {
        val digitsOnly = phone.filter { it.isDigit() }.take(10)
        _uiState.update { it.copy(partyPhone = digitsOnly, partyError = null) }
        viewModelScope.launch { prefs.saveDetails(phone = digitsOnly) }
    }

    fun onPartyDateSelected(formattedDate: String) {
        _uiState.update { it.copy(partyDate = formattedDate, partyError = null) }
    }

    fun selectPartyPersons(count: Int) {
        _uiState.update { it.copy(partyPersons = count) }
    }

    fun updatePartyPackQuantity(pack: PartyPackOption, delta: Int) {
        _uiState.update { state ->
            val currentQty = state.partyPackQuantities[pack.id] ?: 0
            val nextQty = (currentQty + delta).coerceAtLeast(0)
            val updated = if (nextQty == 0) {
                state.partyPackQuantities - pack.id
            } else {
                state.partyPackQuantities + (pack.id to nextQty)
            }
            state.copy(partyPackQuantities = updated, partyError = null)
        }
    }

    fun onPartyNotesChanged(notes: String) {
        _uiState.update { it.copy(partyNotes = notes) }
    }

    fun validateAndBuildPartyWhatsAppMessage(): String? {
        val state = _uiState.value
        val name = state.partyName.trim()
        val phone = state.partyPhone.trim()
        val date = state.partyDate.trim()

        val errorMsg = when {
            name.length < 2 -> "Please enter your name"
            phone.length != 10 -> "Please enter a valid 10-digit phone number"
            date.isBlank() -> "Please select your event date"
            state.totalPartyPackCount == 0 -> "Please select at least 1 Biryani pack for the party"
            else -> null
        }

        if (errorMsg != null) {
            _uiState.update { it.copy(partyError = errorMsg) }
            return null
        }

        val selectedPacks = MenuRepository.partyBiryaniPacks.mapNotNull { pack ->
            val qty = state.partyPackQuantities[pack.id] ?: 0
            if (qty > 0) pack to qty else null
        }

        val builder = StringBuilder()
        builder.appendLine("🎉 *PARTY ORDER INQUIRY — ${MenuRepository.KITCHEN_NAME}*")
        builder.appendLine("📍 ${MenuRepository.KITCHEN_LOCATION}")
        builder.appendLine()
        builder.appendLine("🎊 *Occasion:* ${state.partyOccasion.displayName}")
        builder.appendLine("👤 *Name:* $name")
        builder.appendLine("📞 *Phone:* $phone")
        builder.appendLine("📅 *Event Date:* $date")
        builder.appendLine("👥 *Number of Persons:* ${state.partyPersons}")
        builder.appendLine()
        builder.appendLine("🍛 *Selected Biryani Packs:*")
        selectedPacks.forEachIndexed { idx, (pack, qty) ->
            builder.appendLine("${idx + 1}. ${pack.title} — ${pack.packName} × $qty = ₹${pack.price * qty}")
        }
        builder.appendLine()
        builder.appendLine("💰 *Estimated Pack Total:* ₹${state.partyPacksTotal}")
        if (state.partyNotes.isNotBlank()) {
            builder.appendLine("📝 *Extra Requests:* ${state.partyNotes.trim()}")
        }
        builder.appendLine("⏰ *Note:* Please place order at least 5-6 hours in advance.")
        return builder.toString().trim()
    }

    fun filteredHomeSearchResults(): List<MenuItem> {
        val q = _uiState.value.homeSearchQuery.trim()
        if (q.isBlank()) return emptyList()
        return MenuRepository.allMenuItems.filter { item ->
            item.name.contains(q, ignoreCase = true) ||
                item.category.displayName.contains(q, ignoreCase = true) ||
                item.description.contains(q, ignoreCase = true)
        }
    }

    fun filteredMenuItems(): List<MenuItem> {
        val state = _uiState.value
        val q = state.menuSearchQuery.trim()
        return MenuRepository.allMenuItems.filter { item ->
            val matchesCategory = state.selectedCategory == null || item.category == state.selectedCategory
            val matchesDietary = when (state.dietaryFilter) {
                DietaryFilter.ALL -> true
                DietaryFilter.VEG -> item.dietaryType == DietaryType.VEG
                DietaryFilter.NON_VEG -> item.dietaryType == DietaryType.NON_VEG
            }
            val matchesQuery = q.isBlank() ||
                item.name.contains(q, ignoreCase = true) ||
                item.category.displayName.contains(q, ignoreCase = true) ||
                item.description.contains(q, ignoreCase = true)
            matchesCategory && matchesDietary && matchesQuery
        }
    }
}
