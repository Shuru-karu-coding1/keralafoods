package com.example.data

import com.example.R
import com.example.model.CartItem
import com.example.model.Dish
import com.example.model.DishArtworkType
import com.example.model.DishVisual
import com.example.model.FoodCategory
import com.example.model.KitchenOrder
import com.example.model.OrderStatus
import com.example.model.OrderType
import com.example.model.PortionOption
import com.example.model.PromoCode
import com.example.model.SpiceLevel

object KeralaMenuCatalog {

    private val mealPortions = listOf(
        PortionOption("regular", "Regular", 0),
        PortionOption("large", "Large", 60),
        PortionOption("family", "Family Pack", 140)
    )

    private val breakfastPortions = listOf(
        PortionOption("regular", "Regular (2 pcs)", 0),
        PortionOption("large", "Hearty (4 pcs)", 70)
    )

    private val sadyaPortions = listOf(
        PortionOption("regular", "Classic Leaf", 0),
        PortionOption("large", "Royal Onam Feast", 110)
    )

    private val seafoodPortions = listOf(
        PortionOption("regular", "Single Fish", 0),
        PortionOption("large", "Jumbo Catch", 130)
    )

    private val snackPortions = listOf(
        PortionOption("regular", "Standard Plate", 0),
        PortionOption("large", "Sharing Box (2x)", 65)
    )

    private val beveragePortions = listOf(
        PortionOption("regular", "Single Glass", 0),
        PortionOption("large", "Brass Pot (2x)", 35)
    )

    val dishes: List<Dish> = listOf(
        Dish(
            id = "appam_stew",
            name = "Appam with Vegetable Stew",
            malayalamSubtitle = "Palappam & Ishtu",
            description = "Lace-edged fermented rice hoppers paired with creamy coconut milk stew simmered with curry leaves, ginger, and garden vegetables.",
            priceInRupees = 140,
            category = FoodCategory.BREAKFAST,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 12,
            isSignature = true,
            portions = breakfastPortions,
            visual = DishVisual.Photo(R.drawable.img_appam_stew_1796579305081)
        ),
        Dish(
            id = "puttu_kadala",
            name = "Puttu and Kadala Curry",
            malayalamSubtitle = "Chiratta Puttu & Kadala",
            description = "Steamed red-matta rice and fresh grated coconut cylinders served with roasted black chickpea curry tempered in coconut oil.",
            priceInRupees = 130,
            category = FoodCategory.BREAKFAST,
            defaultSpiceLevel = SpiceLevel.MEDIUM,
            isVeg = true,
            prepMinutes = 14,
            isSignature = true,
            portions = listOf(
                PortionOption("regular", "1 Kutty + Curry", 0),
                PortionOption("large", "2 Kutty + Extra Curry", 70)
            ),
            visual = DishVisual.Photo(R.drawable.img_puttu_kadala_1796579304875)
        ),
        Dish(
            id = "kerala_sadya",
            name = "Traditional Kerala Sadya",
            malayalamSubtitle = "Vazhayila Sadya",
            description = "Authentic banana-leaf feast featuring Palakkadan matta rice, parippu, sambar, avial, thoran, olan, pickle, pappadam, and warm palada payasam.",
            priceInRupees = 280,
            category = FoodCategory.SADYA_MEALS,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 18,
            isSignature = true,
            portions = sadyaPortions,
            visual = DishVisual.Photo(R.drawable.img_kerala_sadya_1796579305061)
        ),
        Dish(
            id = "karimeen_pollichathu",
            name = "Karimeen Pollichathu (Pearl Spot Fish)",
            malayalamSubtitle = "Kuttanad Backwater Catch",
            description = "Whole Pearl Spot fish marinated in roasted shallots, Malabar pepper, and Kashmiri chilli paste, slow-pan-roasted inside a wilted banana leaf.",
            priceInRupees = 420,
            category = FoodCategory.SEAFOOD,
            defaultSpiceLevel = SpiceLevel.SPICY,
            isVeg = false,
            prepMinutes = 24,
            isSignature = true,
            portions = seafoodPortions,
            visual = DishVisual.Photo(R.drawable.img_karimeen_pollichathu_1796579305957)
        ),
        Dish(
            id = "malabar_biriyani",
            name = "Malabar Chicken Biriyani",
            malayalamSubtitle = "Kozhikodan Dum Biriyani",
            description = "Aromatic short-grain jeerakasala rice layered over spiced chicken masala, ghee-roasted cashews, golden raisins, and crisp caramelized onions with raita.",
            priceInRupees = 260,
            category = FoodCategory.SADYA_MEALS,
            defaultSpiceLevel = SpiceLevel.MEDIUM,
            isVeg = false,
            prepMinutes = 20,
            isSignature = true,
            portions = mealPortions,
            visual = DishVisual.Photo(R.drawable.img_malabar_biriyani_1796579306128)
        ),
        Dish(
            id = "pazham_pori",
            name = "Pazham Pori (Banana Fritters - 3 pcs)",
            malayalamSubtitle = "Ethakka Appam",
            description = "Ripe Nendran plantain slices dipped in lightly sweetened turmeric-rice batter and fried to a crisp golden crunch.",
            priceInRupees = 80,
            category = FoodCategory.SNACKS,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 8,
            isSignature = true,
            portions = snackPortions,
            visual = DishVisual.Illustrated(DishArtworkType.PAZHAM_PORI)
        ),
        Dish(
            id = "sulaimani_tea",
            name = "Sulaimani Tea",
            malayalamSubtitle = "Malabar Spiced Black Tea",
            description = "Bright amber Malabar black tea brewed with crushed green cardamom, cinnamon bark, jaggery warmth, and a squeeze of fresh lime.",
            priceInRupees = 40,
            category = FoodCategory.BEVERAGES,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 5,
            isSignature = true,
            portions = beveragePortions,
            visual = DishVisual.Illustrated(DishArtworkType.SULAIMANI_TEA)
        ),
        Dish(
            id = "prawn_roast",
            name = "Chemmeen Roast (Kerala Prawn Roast)",
            malayalamSubtitle = "Nadan Chemmeen Ularthiyathu",
            description = "Juicy backwater prawns tossed in slow-caramelized shallots, crushed black pepper, kokum tang, and crisp curry leaves.",
            priceInRupees = 380,
            category = FoodCategory.SEAFOOD,
            defaultSpiceLevel = SpiceLevel.SPICY,
            isVeg = false,
            prepMinutes = 18,
            portions = mealPortions,
            visual = DishVisual.Illustrated(DishArtworkType.PRAWN_ROAST)
        ),
        Dish(
            id = "parotta_egg_roast",
            name = "Malabar Parotta & Egg Roast",
            malayalamSubtitle = "Porotta & Mutta Roast",
            description = "Two flaky hand-tossed layered Malabar parottas served with rich tomato-onion Nadan egg roast masala.",
            priceInRupees = 160,
            category = FoodCategory.BREAKFAST,
            defaultSpiceLevel = SpiceLevel.MEDIUM,
            isVeg = false,
            prepMinutes = 15,
            portions = breakfastPortions,
            visual = DishVisual.Illustrated(DishArtworkType.PAROTTA_EGG)
        ),
        Dish(
            id = "uzhunnu_vada",
            name = "Uzhunnu Vada (3 pcs)",
            malayalamSubtitle = "Crispy Lentil Fritters",
            description = "Golden urad dal doughnuts dotted with whole black peppercorns and curry leaves, served with fresh coconut chutney.",
            priceInRupees = 75,
            category = FoodCategory.SNACKS,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 10,
            portions = snackPortions,
            visual = DishVisual.Illustrated(DishArtworkType.UZHUNNU_VADA)
        ),
        Dish(
            id = "sambharam",
            name = "Spiced Sambharam",
            malayalamSubtitle = "Nadan Moru Vellam",
            description = "Cooling churned buttermilk infused with crushed green chilli, ginger, shallots, and fragrant curry leaves.",
            priceInRupees = 45,
            category = FoodCategory.BEVERAGES,
            defaultSpiceLevel = SpiceLevel.MILD,
            isVeg = true,
            prepMinutes = 4,
            portions = beveragePortions,
            visual = DishVisual.Illustrated(DishArtworkType.SAMBHARAM)
        )
    )

    val promoCodes: List<PromoCode> = listOf(
        PromoCode(
            code = "KERALA10",
            description = "10% off on any order",
            minOrderAmount = 100,
            discountPercent = 10
        ),
        PromoCode(
            code = "SADYA50",
            description = "Flat ₹50 off above ₹300",
            minOrderAmount = 300,
            flatDiscount = 50
        )
    )

    fun seedInitialOrders(): List<KitchenOrder> {
        val karimeen = dishes.first { it.id == "karimeen_pollichathu" }
        val appam = dishes.first { it.id == "appam_stew" }
        val items = listOf(
            CartItem(
                cartItemId = "seed_1",
                dish = karimeen,
                portion = karimeen.portions.first(),
                spiceLevel = SpiceLevel.SPICY,
                specialInstructions = "Extra lime wedge on side",
                quantity = 1
            ),
            CartItem(
                cartItemId = "seed_2",
                dish = appam,
                portion = appam.portions.first(),
                spiceLevel = SpiceLevel.MILD,
                specialInstructions = "",
                quantity = 2
            )
        )
        val itemTotal = items.sumOf { it.lineTotal }
        val gst = (itemTotal * 0.05).toInt()
        return listOf(
            KitchenOrder(
                orderId = "#KF-1041",
                items = items,
                orderType = OrderType.DINE_IN,
                tableNumber = "Table 7",
                deliveryAddress = "",
                promoCode = null,
                itemTotal = itemTotal,
                discountAmount = 0,
                gstAmount = gst,
                grandTotal = itemTotal + gst,
                status = OrderStatus.PREPARING,
                placedTimeLabel = "Just now",
                estimatedMinutes = 18
            )
        )
    }
}
