package com.example

import com.example.data.MenuRepository
import com.example.model.MenuCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MenuAndCartTest {

    @Test
    fun verifyMenuCatalogCountsAndBestSellers() {
        assertEquals(27, MenuRepository.allMenuItems.size)
        assertEquals(6, MenuCategory.entries.size)

        val bestSellerNames = MenuRepository.bestSellers.map { it.name }.toSet()
        assertTrue(bestSellerNames.contains("Chicken Dum Biryani"))
        assertTrue(bestSellerNames.contains("Chicken Pakodi"))
        assertTrue(bestSellerNames.contains("Kaju Chicken Pakodi"))
    }

    @Test
    fun verifyExactSignaturePrices() {
        val cdb = MenuRepository.allMenuItems.first { it.id == "chicken_dum_biryani" }
        assertEquals(listOf(180, 350, 660, 980), cdb.variants.map { it.price })

        val cp = MenuRepository.allMenuItems.first { it.id == "chicken_pulao" }
        assertEquals(listOf(190, 360, 700, 1040), cp.variants.map { it.price })

        val chapathi = MenuRepository.allMenuItems.first { it.id == "aashirvaad_chapathi" }
        assertEquals(20, chapathi.defaultVariant.price)

        val pbm = MenuRepository.allMenuItems.first { it.id == "paneer_butter_masala" }
        assertEquals(listOf(130, 250), pbm.variants.map { it.price })
    }
}
