package com.example

import com.example.data.KeralaMenuCatalog
import com.example.model.FoodCategory
import com.example.model.MainTab
import com.example.model.OrderStatus
import com.example.model.OrderType
import com.example.model.SpiceLevel
import com.example.ui.KeralaFoodsViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KeralaFoodsViewModelTest {

    @Test
    fun `menu contains all 7 signature dishes and filters by category and search`() {
        val vm = KeralaFoodsViewModel()
        val all = vm.uiState.value.filteredDishes
        assertTrue(all.any { it.name.contains("Appam with Vegetable Stew") && it.priceInRupees == 140 })
        assertTrue(all.any { it.name.contains("Puttu and Kadala Curry") && it.priceInRupees == 130 })
        assertTrue(all.any { it.name.contains("Traditional Kerala Sadya") && it.priceInRupees == 280 })
        assertTrue(all.any { it.name.contains("Karimeen Pollichathu") && it.priceInRupees == 420 })
        assertTrue(all.any { it.name.contains("Malabar Chicken Biriyani") && it.priceInRupees == 260 })
        assertTrue(all.any { it.name.contains("Pazham Pori") && it.priceInRupees == 80 })
        assertTrue(all.any { it.name.contains("Sulaimani Tea") && it.priceInRupees == 40 })

        vm.selectCategory(FoodCategory.SEAFOOD)
        assertTrue(vm.uiState.value.filteredDishes.all { it.category == FoodCategory.SEAFOOD })

        vm.selectCategory(FoodCategory.ALL)
        vm.updateSearchQuery("Karimeen")
        assertEquals(1, vm.uiState.value.filteredDishes.size)
    }

    @Test
    fun `cart calculates promo discount and 5 percent GST accurately`() {
        val vm = KeralaFoodsViewModel()
        val sadya = KeralaMenuCatalog.dishes.first { it.id == "kerala_sadya" } // ₹280
        val tea = KeralaMenuCatalog.dishes.first { it.id == "sulaimani_tea" } // ₹40

        vm.addToCart(sadya, sadya.portions.first(), SpiceLevel.MILD, "", 1)
        vm.addToCart(tea, tea.portions.first(), SpiceLevel.MILD, "", 1)

        // Subtotal = 320, GST 5% = 16, Grand Total = 336
        assertEquals(320, vm.uiState.value.billSummary.itemTotal)
        assertEquals(16, vm.uiState.value.billSummary.gstAmount)
        assertEquals(336, vm.uiState.value.billSummary.grandTotal)

        vm.applyPromoCode("SADYA50")
        // 320 - 50 = 270; 5% of 270 = 13.5 -> 14; grand total = 284
        assertEquals(50, vm.uiState.value.billSummary.discountAmount)
        assertEquals(14, vm.uiState.value.billSummary.gstAmount)
        assertEquals(284, vm.uiState.value.billSummary.grandTotal)
    }

    @Test
    fun `placing order validates inputs generates KF order id and syncs with kitchen queue`() {
        val vm = KeralaFoodsViewModel()
        val appam = KeralaMenuCatalog.dishes.first { it.id == "appam_stew" }
        vm.addToCart(appam, appam.portions.first(), SpiceLevel.MEDIUM, "Extra curry leaves", 2)

        vm.selectOrderType(OrderType.DINE_IN)
        vm.placeOrder()
        assertNotNull(vm.uiState.value.checkoutValidationError)

        vm.updateTableNumber("4")
        vm.placeOrder()

        assertNull(vm.uiState.value.checkoutValidationError)
        assertTrue(vm.uiState.value.cartItems.isEmpty())
        assertEquals(MainTab.TRACKER, vm.uiState.value.selectedTab)

        val placed = vm.uiState.value.activeTrackedOrder
        assertNotNull(placed)
        assertEquals("#KF-1042", placed!!.orderId)
        assertEquals("Table 4", placed.tableNumber)
        assertEquals(OrderStatus.ORDER_RECEIVED, placed.status)

        vm.advanceOrderStatus("#KF-1042")
        assertEquals(OrderStatus.PREPARING, vm.uiState.value.activeTrackedOrder!!.status)

        vm.advanceOrderStatus("#KF-1042")
        assertEquals(OrderStatus.READY, vm.uiState.value.activeTrackedOrder!!.status)

        vm.advanceOrderStatus("#KF-1042")
        assertEquals(OrderStatus.COMPLETED, vm.uiState.value.activeTrackedOrder!!.status)
    }
}
