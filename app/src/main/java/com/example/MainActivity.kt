package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.SoupKitchen
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.SoupKitchen
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.MainTab
import com.example.ui.KeralaFoodsViewModel
import com.example.ui.screens.CartCheckoutScreen
import com.example.ui.screens.DishCustomizationSheet
import com.example.ui.screens.KitchenQueueScreen
import com.example.ui.screens.MenuBrowseScreen
import com.example.ui.screens.OrderTrackerScreen
import com.example.ui.theme.BananaLeafGreen
import com.example.ui.theme.BananaLeafTint
import com.example.ui.theme.KeralaFoodsTheme
import com.example.ui.theme.TurmericDeepText
import com.example.ui.theme.TurmericGold

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KeralaFoodsTheme {
                KeralaFoodsApp()
            }
        }
    }
}

@Composable
fun KeralaFoodsApp(
    viewModel: KeralaFoodsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.lastAddedBannerMessage) {
        val message = uiState.lastAddedBannerMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearAddedBanner()
        }
    }

    if (uiState.isCartOpen) {
        CartCheckoutScreen(
            uiState = uiState,
            onBack = viewModel::closeCart,
            onIncrementItem = viewModel::incrementCartItem,
            onDecrementItem = viewModel::decrementCartItem,
            onRemoveItem = viewModel::removeCartItem,
            onSelectOrderType = viewModel::selectOrderType,
            onTableNumberChange = viewModel::updateTableNumber,
            onDeliveryAddressChange = viewModel::updateDeliveryAddress,
            onPromoInputChange = viewModel::updatePromoInput,
            onApplyPromo = viewModel::applyPromoCode,
            onRemovePromo = viewModel::removePromoCode,
            onPlaceOrder = viewModel::placeOrder
        )
    } else {
        BackHandler(enabled = uiState.selectedTab != MainTab.MENU) {
            viewModel.selectTab(MainTab.MENU)
        }

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                KeralaBottomBar(
                    selectedTab = uiState.selectedTab,
                    hasActiveOrder = uiState.activeTrackedOrder != null,
                    pendingKitchenCount = uiState.pendingKitchenCount,
                    onSelectTab = viewModel::selectTab
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .windowInsetsPadding(WindowInsets.statusBars)
            ) {
                when (uiState.selectedTab) {
                    MainTab.MENU -> {
                        MenuBrowseScreen(
                            uiState = uiState,
                            onToggleDelivery = viewModel::setDeliveryMode,
                            onSearchQueryChange = viewModel::updateSearchQuery,
                            onSelectCategory = viewModel::selectCategory,
                            onDishClick = viewModel::openCustomizationSheet,
                            onOpenCart = viewModel::openCart
                        )
                    }
                    MainTab.TRACKER -> {
                        OrderTrackerScreen(
                            uiState = uiState,
                            onSelectOrder = viewModel::selectTrackedOrder,
                            onOrderMoreClick = { viewModel.selectTab(MainTab.MENU) },
                            onOpenKitchenQueue = { viewModel.selectTab(MainTab.KITCHEN) }
                        )
                    }
                    MainTab.KITCHEN -> {
                        KitchenQueueScreen(
                            uiState = uiState,
                            onToggleShowCompleted = viewModel::setKitchenShowCompleted,
                            onAdvanceOrderStatus = viewModel::advanceOrderStatus,
                            onTrackOrder = { orderId ->
                                viewModel.selectTrackedOrder(orderId)
                                viewModel.selectTab(MainTab.TRACKER)
                            }
                        )
                    }
                }
            }
        }
    }

    val customizingDish = uiState.customizingDish
    if (customizingDish != null) {
        DishCustomizationSheet(
            dish = customizingDish,
            onDismiss = viewModel::dismissCustomizationSheet,
            onAddToCart = { portion, spiceLevel, instructions, quantity ->
                viewModel.addToCart(
                    dish = customizingDish,
                    portion = portion,
                    spiceLevel = spiceLevel,
                    specialInstructions = instructions,
                    quantity = quantity
                )
            }
        )
    }
}

@Composable
private fun KeralaBottomBar(
    selectedTab: MainTab,
    hasActiveOrder: Boolean,
    pendingKitchenCount: Int,
    onSelectTab: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        MainTab.entries.forEach { tab ->
            val selected = selectedTab == tab
            val selectedIcon = when (tab) {
                MainTab.MENU -> Icons.Rounded.RestaurantMenu
                MainTab.TRACKER -> Icons.Rounded.ReceiptLong
                MainTab.KITCHEN -> Icons.Rounded.SoupKitchen
            }
            val unselectedIcon = when (tab) {
                MainTab.MENU -> Icons.Outlined.RestaurantMenu
                MainTab.TRACKER -> Icons.Outlined.ReceiptLong
                MainTab.KITCHEN -> Icons.Outlined.SoupKitchen
            }

            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = {
                    BadgedBox(
                        badge = {
                            when {
                                tab == MainTab.KITCHEN && pendingKitchenCount > 0 -> {
                                    Badge(
                                        containerColor = TurmericGold,
                                        contentColor = TurmericDeepText
                                    ) {
                                        Text(pendingKitchenCount.toString())
                                    }
                                }
                                tab == MainTab.TRACKER && hasActiveOrder -> {
                                    Badge(containerColor = BananaLeafGreen)
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (selected) selectedIcon else unselectedIcon,
                            contentDescription = tab.label
                        )
                    }
                },
                label = {
                    Text(
                        text = tab.label,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BananaLeafGreen,
                    selectedTextColor = BananaLeafGreen,
                    indicatorColor = BananaLeafTint,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.testTag("bottom_nav_${tab.name}")
            )
        }
    }
}
