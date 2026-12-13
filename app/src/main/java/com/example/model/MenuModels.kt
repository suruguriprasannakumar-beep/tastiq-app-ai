package com.example.model

import androidx.annotation.DrawableRes

enum class MenuCategory(
    val displayName: String,
    val shortTitle: String,
    val subtitle: String
) {
    BIRYANIS_PULAOS("Biryanis & Pulaos", "Biryanis", "Slow-cooked Dum & Pulao"),
    CHICKEN_STARTERS("Chicken Starters", "Starters", "Crispy Pakodis & Roasts"),
    EGG_SPECIALS("Egg Specials", "Egg Specials", "Homestyle Egg Delights"),
    COMBOS("Combos", "Combos", "Hearty Rice Meals"),
    VEG_ITEMS("Veg Items", "Veg Items", "Fragrant Rice Bowls"),
    CHAPATHI_CURRIES("Chapathi & Curries", "Chapathi", "Fresh Rotis & Gravies")
}

enum class DietaryType(val label: String) {
    VEG("Veg"),
    NON_VEG("Non-Veg")
}

data class MenuVariant(
    val id: String,
    val label: String,
    val price: Int
)

data class MenuItem(
    val id: String,
    val name: String,
    val description: String,
    val category: MenuCategory,
    val dietaryType: DietaryType,
    @DrawableRes val imageRes: Int,
    val variants: List<MenuVariant>,
    val isBestSeller: Boolean = false,
    val unitSuffix: String? = null
) {
    val defaultVariant: MenuVariant get() = variants.first()
    val hasMultipleVariants: Boolean get() = variants.size > 1
}

data class CartItem(
    val menuItem: MenuItem,
    val variant: MenuVariant,
    val quantity: Int
) {
    val key: String get() = "${menuItem.id}__${variant.id}"
    val lineTotal: Int get() = variant.price * quantity
}

enum class PartyOccasion(val displayName: String, val subtitle: String) {
    BIRTHDAY("Birthday Functions", "Celebrations & kids' parties"),
    FAMILY_GATHERING("Family Gatherings", "Warm homestyle feasts"),
    SMALL_EVENTS("Small Events", "Housewarming & pujas"),
    SPECIAL_OCCASIONS("Special Occasions", "Anniversaries & get-togethers")
}

data class PartyPackOption(
    val id: String,
    val title: String,
    val packName: String,
    val servesRange: String,
    val price: Int
)
