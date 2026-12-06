package com.example.model

import androidx.annotation.DrawableRes

enum class FoodCategory(val label: String) {
    ALL("All"),
    BREAKFAST("Breakfast"),
    SADYA_MEALS("Sadya & Meals"),
    SEAFOOD("Seafood Specials"),
    SNACKS("Snacks (Palaharam)"),
    BEVERAGES("Beverages")
}

enum class SpiceLevel(val label: String) {
    MILD("Mild"),
    MEDIUM("Medium"),
    SPICY("Spicy")
}

data class PortionOption(
    val id: String,
    val label: String,
    val extraPrice: Int
)

enum class DishArtworkType {
    PAZHAM_PORI,
    SULAIMANI_TEA,
    PRAWN_ROAST,
    PAROTTA_EGG,
    UZHUNNU_VADA,
    SAMBHARAM
}

sealed interface DishVisual {
    data class Photo(@DrawableRes val resId: Int) : DishVisual
    data class Illustrated(val artworkType: DishArtworkType) : DishVisual
}

data class Dish(
    val id: String,
    val name: String,
    val malayalamSubtitle: String,
    val description: String,
    val priceInRupees: Int,
    val category: FoodCategory,
    val defaultSpiceLevel: SpiceLevel,
    val isVeg: Boolean,
    val prepMinutes: Int,
    val isSignature: Boolean = false,
    val portions: List<PortionOption>,
    val visual: DishVisual
)

data class CartItem(
    val cartItemId: String,
    val dish: Dish,
    val portion: PortionOption,
    val spiceLevel: SpiceLevel,
    val specialInstructions: String,
    val quantity: Int
) {
    val unitPrice: Int
        get() = dish.priceInRupees + portion.extraPrice

    val lineTotal: Int
        get() = unitPrice * quantity
}

enum class OrderType(val label: String) {
    DINE_IN("Dine-in"),
    TAKEAWAY("Takeaway"),
    HOME_DELIVERY("Home Delivery")
}

enum class OrderStatus(val stepIndex: Int) {
    ORDER_RECEIVED(0),
    PREPARING(1),
    READY(2),
    COMPLETED(3);

    fun customerLabel(orderType: OrderType): String = when (this) {
        ORDER_RECEIVED -> "Order Received"
        PREPARING -> "Preparing in Kitchen"
        READY -> if (orderType == OrderType.HOME_DELIVERY) "Out for Delivery" else "Ready for Pickup"
        COMPLETED -> if (orderType == OrderType.HOME_DELIVERY) "Delivered" else "Served / Picked Up"
    }

    fun kitchenActionLabel(orderType: OrderType): String? = when (this) {
        ORDER_RECEIVED -> "Start Preparing"
        PREPARING -> if (orderType == OrderType.HOME_DELIVERY) "Send for Delivery" else "Mark Ready"
        READY -> "Complete Order"
        COMPLETED -> null
    }

    fun nextStatus(): OrderStatus? = when (this) {
        ORDER_RECEIVED -> PREPARING
        PREPARING -> READY
        READY -> COMPLETED
        COMPLETED -> null
    }
}

data class KitchenOrder(
    val orderId: String,
    val items: List<CartItem>,
    val orderType: OrderType,
    val tableNumber: String,
    val deliveryAddress: String,
    val promoCode: String?,
    val itemTotal: Int,
    val discountAmount: Int,
    val gstAmount: Int,
    val grandTotal: Int,
    val status: OrderStatus,
    val placedTimeLabel: String,
    val estimatedMinutes: Int
) {
    val totalItemCount: Int
        get() = items.sumOf { it.quantity }
}

data class PromoCode(
    val code: String,
    val description: String,
    val minOrderAmount: Int,
    val discountPercent: Int = 0,
    val flatDiscount: Int = 0
)

data class BillSummary(
    val itemTotal: Int = 0,
    val discountAmount: Int = 0,
    val gstAmount: Int = 0,
    val grandTotal: Int = 0
)

enum class MainTab(val label: String) {
    MENU("Menu"),
    TRACKER("Track Order"),
    KITCHEN("Kitchen")
}
