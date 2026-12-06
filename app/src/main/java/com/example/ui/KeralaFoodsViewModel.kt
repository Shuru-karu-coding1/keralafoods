package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.KeralaMenuCatalog
import com.example.model.BillSummary
import com.example.model.CartItem
import com.example.model.Dish
import com.example.model.FoodCategory
import com.example.model.KitchenOrder
import com.example.model.MainTab
import com.example.model.OrderStatus
import com.example.model.OrderType
import com.example.model.PortionOption
import com.example.model.PromoCode
import com.example.model.SpiceLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

data class KeralaFoodsUiState(
    val selectedTab: MainTab = MainTab.MENU,
    val isCartOpen: Boolean = false,
    val isDeliveryMode: Boolean = true,
    val searchQuery: String = "",
    val selectedCategory: FoodCategory = FoodCategory.ALL,
    val allDishes: List<Dish> = KeralaMenuCatalog.dishes,
    val customizingDish: Dish? = null,
    val cartItems: List<CartItem> = emptyList(),
    val orderType: OrderType = OrderType.HOME_DELIVERY,
    val tableNumber: String = "",
    val deliveryAddress: String = "",
    val promoInput: String = "",
    val appliedPromo: PromoCode? = null,
    val promoMessage: String? = null,
    val promoIsError: Boolean = false,
    val checkoutValidationError: String? = null,
    val orders: List<KitchenOrder> = KeralaMenuCatalog.seedInitialOrders(),
    val activeTrackedOrderId: String? = "#KF-1041",
    val kitchenShowCompleted: Boolean = false,
    val lastAddedBannerMessage: String? = null
) {
    val filteredDishes: List<Dish>
        get() {
            val query = searchQuery.trim().lowercase()
            return allDishes.filter { dish ->
                val matchesCategory = selectedCategory == FoodCategory.ALL || dish.category == selectedCategory
                val matchesQuery = query.isEmpty() ||
                    dish.name.lowercase().contains(query) ||
                    dish.malayalamSubtitle.lowercase().contains(query) ||
                    dish.description.lowercase().contains(query) ||
                    dish.category.label.lowercase().contains(query)
                matchesCategory && matchesQuery
            }
        }

    val totalCartCount: Int
        get() = cartItems.sumOf { it.quantity }

    val billSummary: BillSummary
        get() {
            val itemTotal = cartItems.sumOf { it.lineTotal }
            if (itemTotal == 0) return BillSummary()
            val validPromo = appliedPromo?.takeIf { itemTotal >= it.minOrderAmount }
            val discount = when {
                validPromo == null -> 0
                validPromo.discountPercent > 0 -> ((itemTotal * validPromo.discountPercent) / 100.0).roundToInt()
                else -> validPromo.flatDiscount.coerceAtMost(itemTotal)
            }
            val taxable = (itemTotal - discount).coerceAtLeast(0)
            val gst = (taxable * 0.05).roundToInt()
            return BillSummary(
                itemTotal = itemTotal,
                discountAmount = discount,
                gstAmount = gst,
                grandTotal = taxable + gst
            )
        }

    val activeTrackedOrder: KitchenOrder?
        get() = orders.find { it.orderId == activeTrackedOrderId } ?: orders.firstOrNull()

    val pendingKitchenCount: Int
        get() = orders.count { it.status != OrderStatus.COMPLETED }
}

class KeralaFoodsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(KeralaFoodsUiState())
    val uiState: StateFlow<KeralaFoodsUiState> = _uiState.asStateFlow()

    private var nextOrderNumber = 1042

    fun selectTab(tab: MainTab) {
        _uiState.update {
            it.copy(
                selectedTab = tab,
                isCartOpen = false,
                checkoutValidationError = null
            )
        }
    }

    fun openCart() {
        _uiState.update { it.copy(isCartOpen = true, checkoutValidationError = null) }
    }

    fun closeCart() {
        _uiState.update { it.copy(isCartOpen = false, checkoutValidationError = null) }
    }

    fun setDeliveryMode(isDelivery: Boolean) {
        _uiState.update { state ->
            val updatedOrderType = if (isDelivery) {
                OrderType.HOME_DELIVERY
            } else {
                if (state.orderType == OrderType.DINE_IN) OrderType.DINE_IN else OrderType.TAKEAWAY
            }
            state.copy(
                isDeliveryMode = isDelivery,
                orderType = updatedOrderType,
                checkoutValidationError = null
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: FoodCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun openCustomizationSheet(dish: Dish) {
        _uiState.update { it.copy(customizingDish = dish) }
    }

    fun dismissCustomizationSheet() {
        _uiState.update { it.copy(customizingDish = null) }
    }

    fun addToCart(
        dish: Dish,
        portion: PortionOption,
        spiceLevel: SpiceLevel,
        specialInstructions: String,
        quantity: Int
    ) {
        val cleanedInstructions = specialInstructions.trim()
        _uiState.update { state ->
            val existingIndex = state.cartItems.indexOfFirst {
                it.dish.id == dish.id &&
                    it.portion.id == portion.id &&
                    it.spiceLevel == spiceLevel &&
                    it.specialInstructions.equals(cleanedInstructions, ignoreCase = true)
            }
            val updatedCart = state.cartItems.toMutableList()
            if (existingIndex >= 0) {
                val existing = updatedCart[existingIndex]
                updatedCart[existingIndex] = existing.copy(quantity = existing.quantity + quantity)
            } else {
                updatedCart.add(
                    CartItem(
                        cartItemId = "${dish.id}_${portion.id}_${spiceLevel.name}_${System.nanoTime()}",
                        dish = dish,
                        portion = portion,
                        spiceLevel = spiceLevel,
                        specialInstructions = cleanedInstructions,
                        quantity = quantity
                    )
                )
            }
            state.copy(
                cartItems = updatedCart,
                customizingDish = null,
                lastAddedBannerMessage = "Added ${quantity}x ${dish.name}"
            )
        }
    }

    fun clearAddedBanner() {
        _uiState.update { it.copy(lastAddedBannerMessage = null) }
    }

    fun incrementCartItem(cartItemId: String) {
        _uiState.update { state ->
            val updated = state.cartItems.map {
                if (it.cartItemId == cartItemId) it.copy(quantity = it.quantity + 1) else it
            }
            state.copy(cartItems = updated)
        }
    }

    fun decrementCartItem(cartItemId: String) {
        _uiState.update { state ->
            val updated = state.cartItems.mapNotNull {
                if (it.cartItemId == cartItemId) {
                    if (it.quantity > 1) it.copy(quantity = it.quantity - 1) else null
                } else {
                    it
                }
            }
            reconcilePromoWithCart(state.copy(cartItems = updated))
        }
    }

    fun removeCartItem(cartItemId: String) {
        _uiState.update { state ->
            val updated = state.cartItems.filterNot { it.cartItemId == cartItemId }
            reconcilePromoWithCart(state.copy(cartItems = updated))
        }
    }

    private fun reconcilePromoWithCart(state: KeralaFoodsUiState): KeralaFoodsUiState {
        val subtotal = state.cartItems.sumOf { it.lineTotal }
        val promo = state.appliedPromo
        return if (promo != null && subtotal < promo.minOrderAmount) {
            state.copy(
                appliedPromo = null,
                promoMessage = "Add ₹${promo.minOrderAmount - subtotal} more to re-apply ${promo.code}",
                promoIsError = true
            )
        } else {
            state
        }
    }

    fun selectOrderType(orderType: OrderType) {
        _uiState.update {
            it.copy(
                orderType = orderType,
                isDeliveryMode = orderType == OrderType.HOME_DELIVERY,
                checkoutValidationError = null
            )
        }
    }

    fun updateTableNumber(table: String) {
        _uiState.update { it.copy(tableNumber = table, checkoutValidationError = null) }
    }

    fun updateDeliveryAddress(address: String) {
        _uiState.update { it.copy(deliveryAddress = address, checkoutValidationError = null) }
    }

    fun updatePromoInput(code: String) {
        _uiState.update { it.copy(promoInput = code.uppercase(), promoMessage = null, promoIsError = false) }
    }

    fun applyPromoCode(explicitCode: String? = null) {
        val codeToCheck = (explicitCode ?: _uiState.value.promoInput).trim().uppercase()
        if (codeToCheck.isEmpty()) {
            _uiState.update { it.copy(promoMessage = "Enter a promo code", promoIsError = true) }
            return
        }
        val matched = KeralaMenuCatalog.promoCodes.find { it.code == codeToCheck }
        if (matched == null) {
            _uiState.update {
                it.copy(
                    promoInput = codeToCheck,
                    appliedPromo = null,
                    promoMessage = "Invalid code. Try KERALA10 or SADYA50",
                    promoIsError = true
                )
            }
            return
        }
        val subtotal = _uiState.value.cartItems.sumOf { it.lineTotal }
        if (subtotal < matched.minOrderAmount) {
            _uiState.update {
                it.copy(
                    promoInput = codeToCheck,
                    appliedPromo = null,
                    promoMessage = "Minimum order ₹${matched.minOrderAmount} required for ${matched.code}",
                    promoIsError = true
                )
            }
            return
        }
        _uiState.update {
            it.copy(
                promoInput = codeToCheck,
                appliedPromo = matched,
                promoMessage = "${matched.code} applied (${matched.description})",
                promoIsError = false
            )
        }
    }

    fun removePromoCode() {
        _uiState.update {
            it.copy(
                promoInput = "",
                appliedPromo = null,
                promoMessage = null,
                promoIsError = false
            )
        }
    }

    fun placeOrder() {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return

        when (state.orderType) {
            OrderType.DINE_IN -> {
                if (state.tableNumber.trim().isEmpty()) {
                    _uiState.update {
                        it.copy(checkoutValidationError = "Please enter your Table Number for Dine-in.")
                    }
                    return
                }
            }
            OrderType.HOME_DELIVERY -> {
                if (state.deliveryAddress.trim().length < 5) {
                    _uiState.update {
                        it.copy(checkoutValidationError = "Please enter a complete delivery address.")
                    }
                    return
                }
            }
            OrderType.TAKEAWAY -> Unit
        }

        val summary = state.billSummary
        val orderId = "#KF-$nextOrderNumber"
        nextOrderNumber += 1

        val timeLabel = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
        val maxPrep = state.cartItems.maxOfOrNull { it.dish.prepMinutes } ?: 15
        val estimatedMins = if (state.orderType == OrderType.HOME_DELIVERY) maxPrep + 15 else maxPrep

        val formattedTable = state.tableNumber.trim().let { raw ->
            if (raw.startsWith("table", ignoreCase = true)) raw else "Table $raw"
        }

        val newOrder = KitchenOrder(
            orderId = orderId,
            items = state.cartItems,
            orderType = state.orderType,
            tableNumber = if (state.orderType == OrderType.DINE_IN) formattedTable else "",
            deliveryAddress = if (state.orderType == OrderType.HOME_DELIVERY) state.deliveryAddress.trim() else "",
            promoCode = state.appliedPromo?.code,
            itemTotal = summary.itemTotal,
            discountAmount = summary.discountAmount,
            gstAmount = summary.gstAmount,
            grandTotal = summary.grandTotal,
            status = OrderStatus.ORDER_RECEIVED,
            placedTimeLabel = timeLabel,
            estimatedMinutes = estimatedMins
        )

        _uiState.update {
            it.copy(
                orders = listOf(newOrder) + it.orders,
                activeTrackedOrderId = orderId,
                cartItems = emptyList(),
                promoInput = "",
                appliedPromo = null,
                promoMessage = null,
                promoIsError = false,
                checkoutValidationError = null,
                isCartOpen = false,
                selectedTab = MainTab.TRACKER
            )
        }
    }

    fun selectTrackedOrder(orderId: String) {
        _uiState.update { it.copy(activeTrackedOrderId = orderId) }
    }

    fun advanceOrderStatus(orderId: String) {
        _uiState.update { state ->
            val updated = state.orders.map { order ->
                if (order.orderId == orderId) {
                    val next = order.status.nextStatus()
                    if (next != null) order.copy(status = next) else order
                } else {
                    order
                }
            }
            state.copy(orders = updated)
        }
    }

    fun setKitchenShowCompleted(showCompleted: Boolean) {
        _uiState.update { it.copy(kitchenShowCompleted = showCompleted) }
    }
}
