package com.example.data

import com.example.R
import com.example.model.DietaryType
import com.example.model.MenuCategory
import com.example.model.MenuItem
import com.example.model.MenuVariant
import com.example.model.PartyPackOption

object MenuRepository {

    const val KITCHEN_NAME = "TASTIQ HOME KITCHEN"
    const val KITCHEN_LOCATION = "Dharmasagar - 506142"
    const val KITCHEN_PHONE = "8179024148"
    const val WHATSAPP_COUNTRY_PREFIX = "91"

    val allMenuItems: List<MenuItem> = listOf(
        // Biryanis & Pulaos
        MenuItem(
            id = "chicken_dum_biryani",
            name = "Chicken Dum Biryani",
            description = "Authentic home-style saffron basmati dum biryani layered with tender marinated chicken, fried onions & mint.",
            category = MenuCategory.BIRYANIS_PULAOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_hero_biryani_1797182418898,
            variants = listOf(
                MenuVariant("cdb_single", "Single", 180),
                MenuVariant("cdb_handi", "Handi", 350),
                MenuVariant("cdb_family", "Family Pack", 660),
                MenuVariant("cdb_jumbo", "Jumbo Pack", 980)
            ),
            isBestSeller = true
        ),
        MenuItem(
            id = "chicken_pulao",
            name = "Chicken Pulao",
            description = "Fragrant Telangana-style chicken pulao simmered in whole spices, ghee & fresh coriander.",
            category = MenuCategory.BIRYANIS_PULAOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_hero_biryani_1797182418898,
            variants = listOf(
                MenuVariant("cp_single", "Single", 190),
                MenuVariant("cp_couple", "Couple Pack", 360),
                MenuVariant("cp_family", "Family Pack", 700),
                MenuVariant("cp_jumbo", "Jumbo Pack", 1040)
            )
        ),
        MenuItem(
            id = "chicken_fry_piece_dum_biryani",
            name = "Chicken Fry Piece Dum Biryani",
            description = "Aromatic dum biryani topped with crispy, spicy masala-roasted chicken fry pieces.",
            category = MenuCategory.BIRYANIS_PULAOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_hero_biryani_1797182418898,
            variants = listOf(
                MenuVariant("cfpdb_single", "Single", 200),
                MenuVariant("cfpdb_handi", "Handi", 380),
                MenuVariant("cfpdb_family", "Family Pack", 720),
                MenuVariant("cfpdb_jumbo", "Jumbo Pack", 1100)
            )
        ),
        MenuItem(
            id = "boneless_chicken_kheema_dum_biryani",
            name = "Boneless Chicken Kheema Dum Biryani",
            description = "Rich minced chicken kheema slow-cooked with aged basmati rice and royal spices.",
            category = MenuCategory.BIRYANIS_PULAOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_hero_biryani_1797182418898,
            variants = listOf(
                MenuVariant("bckdb_single", "Single", 240),
                MenuVariant("bckdb_handi", "Handi", 460),
                MenuVariant("bckdb_family", "Family Pack", 900),
                MenuVariant("bckdb_jumbo", "Jumbo Pack", 1350)
            )
        ),

        // Chicken Starters
        MenuItem(
            id = "chicken_pakodi",
            name = "Chicken Pakodi",
            description = "Crispy golden bite-sized spiced chicken fritters tossed with fried curry leaves & green chillies.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("cpak_std", "Standard", 189)),
            isBestSeller = true
        ),
        MenuItem(
            id = "kaju_chicken_pakodi",
            name = "Kaju Chicken Pakodi",
            description = "Our signature crispy Chicken Pakodi generously tossed with golden ghee-roasted cashews.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("kcpak_std", "Standard", 219)),
            isBestSeller = true
        ),
        MenuItem(
            id = "chicken_fry",
            name = "Chicken Fry",
            description = "Homestyle Telangana spicy pan-roasted chicken with caramelized onions and freshly ground masala.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("cfry_std", "Standard", 179))
        ),
        MenuItem(
            id = "kaju_chicken_fry",
            name = "Kaju Chicken Fry",
            description = "Succulent spicy chicken fry finished with crunchy roasted cashews & aromatic curry leaves.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("kcfry_std", "Standard", 209))
        ),
        MenuItem(
            id = "kaju_ghee_roast",
            name = "Kaju Ghee Roast",
            description = "Fiery, tangy slow-roasted chicken and cashews glazed in pure desi ghee.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("kgr_std", "Standard", 229))
        ),
        MenuItem(
            id = "pepper_chicken",
            name = "Pepper Chicken",
            description = "Bold and aromatic stir-fry tossed in freshly cracked black peppercorn and garlic.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("pchk_std", "Standard", 209))
        ),
        MenuItem(
            id = "kaju_pepper_chicken",
            name = "Kaju Pepper Chicken",
            description = "Cracked black pepper chicken elevated with rich roasted cashews.",
            category = MenuCategory.CHICKEN_STARTERS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chicken_starters_1797182444229,
            variants = listOf(MenuVariant("kpchk_std", "Standard", 239))
        ),

        // Egg Specials
        MenuItem(
            id = "masala_omelette",
            name = "Masala Omelette",
            description = "Fluffy pan-seared double-egg omelette with finely chopped onions, chillies & coriander.",
            category = MenuCategory.EGG_SPECIALS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("mome_std", "Regular", 49))
        ),
        MenuItem(
            id = "egg_burji",
            name = "Egg Burji",
            description = "Street-style spiced scrambled eggs cooked with onions, tomatoes & aromatic herbs.",
            category = MenuCategory.EGG_SPECIALS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("eburji_std", "Regular", 99))
        ),
        MenuItem(
            id = "egg_masala",
            name = "Egg Masala",
            description = "Boiled eggs simmered in a rich, comforting homestyle onion-tomato spiced gravy.",
            category = MenuCategory.EGG_SPECIALS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("emasala_std", "Regular", 99))
        ),
        MenuItem(
            id = "egg_fried_rice",
            name = "Egg Fried Rice",
            description = "Wok-tossed long-grain rice with scrambled eggs, spring onions & mild pepper seasoning.",
            category = MenuCategory.EGG_SPECIALS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("efrice_std", "Regular", 120))
        ),

        // Combos
        MenuItem(
            id = "bagara_rice_chicken_fry",
            name = "Bagara Rice with Chicken Fry",
            description = "Aromatic Telangana Bagara Khana paired with crispy, spicy homestyle Chicken Fry.",
            category = MenuCategory.COMBOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("brcf_std", "Combo Meal", 200))
        ),
        MenuItem(
            id = "white_rice_chicken_curry",
            name = "White Rice with Chicken Curry",
            description = "Steamed sona masoori white rice served with comforting homestyle Chicken Curry.",
            category = MenuCategory.COMBOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("wrcc_std", "Combo Meal", 149))
        ),
        MenuItem(
            id = "white_rice_egg_masala",
            name = "White Rice with Egg Masala",
            description = "Steamed white rice paired with flavorful homestyle Egg Masala gravy.",
            category = MenuCategory.COMBOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("wrem_std", "Combo Meal", 149))
        ),
        MenuItem(
            id = "white_rice_egg_burji",
            name = "White Rice with Egg Burji",
            description = "Steamed white rice served alongside spiced homestyle Egg Burji.",
            category = MenuCategory.COMBOS,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("wreb_std", "Combo Meal", 149))
        ),

        // Veg Items
        MenuItem(
            id = "lemon_rice",
            name = "Lemon Rice",
            description = "Zesty South Indian chitrannam tempered with mustard seeds, peanuts, curry leaves & fresh lemon.",
            category = MenuCategory.VEG_ITEMS,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("lr_std", "Regular", 99))
        ),
        MenuItem(
            id = "tomato_rice",
            name = "Tomato Rice",
            description = "Tangy spiced tomato rice cooked with roasted spices and fresh coriander.",
            category = MenuCategory.VEG_ITEMS,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("tr_std", "Regular", 99))
        ),
        MenuItem(
            id = "jeera_rice",
            name = "Jeera Rice",
            description = "Fluffy basmati rice tempered with fragrant roasted cumin seeds and desi ghee.",
            category = MenuCategory.VEG_ITEMS,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("jr_std", "Regular", 99))
        ),
        MenuItem(
            id = "curd_rice",
            name = "Curd Rice",
            description = "Cool, creamy seasoned curd rice tempered with mustard, ginger & curry leaves.",
            category = MenuCategory.VEG_ITEMS,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_combos_rice_1797182444353,
            variants = listOf(MenuVariant("cr_std", "Regular", 99))
        ),

        // Chapathi & Curries
        MenuItem(
            id = "aashirvaad_chapathi",
            name = "Aashirvaad Chapathi",
            description = "Soft, fresh homemade whole-wheat chapathi prepared with 100% Aashirvaad atta.",
            category = MenuCategory.CHAPATHI_CURRIES,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_chapathi_curries_1797182444764,
            variants = listOf(MenuVariant("ach_pc", "Per Piece", 20)),
            unitSuffix = "per piece"
        ),
        MenuItem(
            id = "paneer_butter_masala",
            name = "Paneer Butter Masala",
            description = "Soft paneer cubes simmered in rich, velvety tomato-cashew butter gravy.",
            category = MenuCategory.CHAPATHI_CURRIES,
            dietaryType = DietaryType.VEG,
            imageRes = R.drawable.img_chapathi_curries_1797182444764,
            variants = listOf(
                MenuVariant("pbm_solo", "Solo", 130),
                MenuVariant("pbm_share", "Share", 250)
            )
        ),
        MenuItem(
            id = "chicken_curry",
            name = "Chicken Curry",
            description = "Classic comforting Telangana homestyle chicken curry with aromatic gravy.",
            category = MenuCategory.CHAPATHI_CURRIES,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chapathi_curries_1797182444764,
            variants = listOf(
                MenuVariant("cc_solo", "Solo", 100),
                MenuVariant("cc_share", "Share", 190)
            )
        ),
        MenuItem(
            id = "chicken_kheema",
            name = "Chicken Kheema",
            description = "Rich minced chicken cooked slowly with whole spices, peas & fresh herbs.",
            category = MenuCategory.CHAPATHI_CURRIES,
            dietaryType = DietaryType.NON_VEG,
            imageRes = R.drawable.img_chapathi_curries_1797182444764,
            variants = listOf(
                MenuVariant("ckh_solo", "Solo", 140),
                MenuVariant("ckh_share", "Share", 270)
            )
        )
    )

    val bestSellers: List<MenuItem> = allMenuItems.filter { it.isBestSeller }

    val partyBiryaniPacks: List<PartyPackOption> = listOf(
        PartyPackOption("p_cdb_handi", "Chicken Dum Biryani", "Handi", "Serves 2–3", 350),
        PartyPackOption("p_cdb_family", "Chicken Dum Biryani", "Family Pack", "Serves 4–5", 660),
        PartyPackOption("p_cdb_jumbo", "Chicken Dum Biryani", "Jumbo Pack", "Serves 7–8", 980),
        PartyPackOption("p_cp_couple", "Chicken Pulao", "Couple Pack", "Serves 2", 360),
        PartyPackOption("p_cp_family", "Chicken Pulao", "Family Pack", "Serves 4–5", 700),
        PartyPackOption("p_cp_jumbo", "Chicken Pulao", "Jumbo Pack", "Serves 7–8", 1040),
        PartyPackOption("p_cfp_handi", "Chicken Fry Piece Dum Biryani", "Handi", "Serves 2–3", 380),
        PartyPackOption("p_cfp_family", "Chicken Fry Piece Dum Biryani", "Family Pack", "Serves 4–5", 720),
        PartyPackOption("p_cfp_jumbo", "Chicken Fry Piece Dum Biryani", "Jumbo Pack", "Serves 7–8", 1100),
        PartyPackOption("p_bck_handi", "Boneless Chicken Kheema Dum Biryani", "Handi", "Serves 2–3", 460),
        PartyPackOption("p_bck_family", "Boneless Chicken Kheema Dum Biryani", "Family Pack", "Serves 4–5", 900),
        PartyPackOption("p_bck_jumbo", "Boneless Chicken Kheema Dum Biryani", "Jumbo Pack", "Serves 7–8", 1350)
    )

    fun categoryImageRes(category: MenuCategory): Int = when (category) {
        MenuCategory.BIRYANIS_PULAOS -> R.drawable.img_hero_biryani_1797182418898
        MenuCategory.CHICKEN_STARTERS -> R.drawable.img_chicken_starters_1797182444229
        MenuCategory.EGG_SPECIALS -> R.drawable.img_combos_rice_1797182444353
        MenuCategory.COMBOS -> R.drawable.img_combos_rice_1797182444353
        MenuCategory.VEG_ITEMS -> R.drawable.img_combos_rice_1797182444353
        MenuCategory.CHAPATHI_CURRIES -> R.drawable.img_chapathi_curries_1797182444764
    }
}
