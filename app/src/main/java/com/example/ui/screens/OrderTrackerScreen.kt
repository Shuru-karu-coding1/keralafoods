package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.OutdoorGrill
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SoupKitchen
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.KitchenOrder
import com.example.model.OrderStatus
import com.example.model.OrderType
import com.example.ui.KeralaFoodsUiState
import com.example.ui.theme.BananaLeafGreen
import com.example.ui.theme.BananaLeafGreenDark
import com.example.ui.theme.BananaLeafTint
import com.example.ui.theme.TurmericCream
import com.example.ui.theme.TurmericDeepText
import com.example.ui.theme.TurmericGold

@Composable
fun OrderTrackerScreen(
    uiState: KeralaFoodsUiState,
    onSelectOrder: (String) -> Unit,
    onOrderMoreClick: () -> Unit,
    onOpenKitchenQueue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeOrder = uiState.activeTrackedOrder

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (activeOrder == null) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ReceiptLong,
                    contentDescription = null,
                    tint = BananaLeafGreen,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "No active orders yet",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Place an order from the Kerala Foods menu to track it live.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = onOrderMoreClick,
                    colors = ButtonDefaults.buttonColors(containerColor = BananaLeafGreen),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Explore Menu")
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxSize()
            ) {
                item {
                    Text(
                        text = "Order Tracker",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Live status synced with Kerala Foods kitchen",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Switch between placed orders if more than one
                if (uiState.orders.size > 1) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(uiState.orders, key = { it.orderId }) { order ->
                                val selected = order.orderId == activeOrder.orderId
                                Surface(
                                    color = if (selected) BananaLeafGreen else MaterialTheme.colorScheme.surfaceContainerLowest,
                                    contentColor = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) BananaLeafGreen else MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .clickable { onSelectOrder(order.orderId) }
                                ) {
                                    Text(
                                        text = order.orderId,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Confirmation & Live Status Hero Card
                item {
                    OrderConfirmationHeroCard(order = activeOrder)
                }

                // Step-by-Step Visual Tracker
                item {
                    OrderStepTrackerCard(order = activeOrder)
                }

                // Order Summary Receipt
                item {
                    OrderReceiptCard(order = activeOrder)
                }

                // Quick Navigation Actions
                item {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(
                            onClick = onOpenKitchenQueue,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, BananaLeafGreen),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("tracker_open_kitchen_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SoupKitchen,
                                contentDescription = null,
                                tint = BananaLeafGreen,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Kitchen Queue",
                                color = BananaLeafGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Button(
                            onClick = onOrderMoreClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = TurmericGold,
                                contentColor = TurmericDeepText
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("tracker_order_more_button")
                        ) {
                            Text(
                                text = "Order More",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun OrderConfirmationHeroCard(order: KitchenOrder) {
    val typeIcon = when (order.orderType) {
        OrderType.DINE_IN -> Icons.Rounded.Restaurant
        OrderType.TAKEAWAY -> Icons.Rounded.Storefront
        OrderType.HOME_DELIVERY -> Icons.Rounded.DeliveryDining
    }
    val typeDetail = when (order.orderType) {
        OrderType.DINE_IN -> "${order.orderType.label} · ${order.tableNumber}"
        OrderType.TAKEAWAY -> "${order.orderType.label} · Pickup Counter"
        OrderType.HOME_DELIVERY -> "${order.orderType.label} · ${order.deliveryAddress}"
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(BananaLeafGreen, BananaLeafGreenDark)
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        color = TurmericGold,
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = TurmericDeepText,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "ORDER ${order.orderId}",
                                style = MaterialTheme.typography.labelMedium,
                                color = TurmericDeepText,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.testTag("tracked_order_id")
                            )
                        }
                    }

                    Text(
                        text = order.placedTimeLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFD7EFE0)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = order.status.customerLabel(order.orderType),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    modifier = Modifier.testTag("tracked_order_status")
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = typeIcon,
                        contentDescription = null,
                        tint = TurmericGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = typeDetail,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE9F6EE)
                    )
                }

                if (order.status != OrderStatus.COMPLETED) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        color = Color(0x28FFFFFF),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "Estimated time: ${order.estimatedMinutes} mins",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

private data class TrackerStep(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val stepIndex: Int
)

@Composable
private fun OrderStepTrackerCard(order: KitchenOrder) {
    val finalLabel = if (order.orderType == OrderType.HOME_DELIVERY) {
        "Out for Delivery"
    } else {
        "Ready for Pickup"
    }
    val finalSubtitle = if (order.orderType == OrderType.HOME_DELIVERY) {
        "Packed hot in banana leaf & dispatched to you"
    } else if (order.orderType == OrderType.DINE_IN) {
        "Plated fresh & arriving at ${order.tableNumber}"
    } else {
        "Hot & packed at the Kerala Foods Pickup Counter"
    }

    val steps = listOf(
        TrackerStep(
            title = "Order Received",
            subtitle = "Ticket confirmed at Kerala Foods kitchen",
            icon = Icons.Rounded.ReceiptLong,
            stepIndex = 0
        ),
        TrackerStep(
            title = "Preparing in Kitchen",
            subtitle = "Roasting spices, coconut & fresh ingredients",
            icon = Icons.Rounded.OutdoorGrill,
            stepIndex = 1
        ),
        TrackerStep(
            title = finalLabel,
            subtitle = finalSubtitle,
            icon = if (order.orderType == OrderType.HOME_DELIVERY) {
                Icons.Rounded.DeliveryDining
            } else {
                Icons.Rounded.Storefront
            },
            stepIndex = 2
        )
    )

    val currentStep = order.status.stepIndex

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Live Preparation Progress",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(14.dp))

            steps.forEachIndexed { index, step ->
                val isDone = currentStep > step.stepIndex || order.status == OrderStatus.COMPLETED
                val isActive = currentStep == step.stepIndex && order.status != OrderStatus.COMPLETED

                val circleBg by animateColorAsState(
                    targetValue = when {
                        isDone -> BananaLeafGreen
                        isActive -> TurmericGold
                        else -> MaterialTheme.colorScheme.surfaceContainer
                    },
                    animationSpec = tween(250),
                    label = "step_bg"
                )
                val iconTint = when {
                    isDone -> Color.White
                    isActive -> TurmericDeepText
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }

                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(circleBg)
                        ) {
                            Icon(
                                imageVector = if (isDone) Icons.Rounded.Check else step.icon,
                                contentDescription = step.title,
                                tint = iconTint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        if (index < steps.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(34.dp)
                                    .background(
                                        if (isDone) BananaLeafGreen else MaterialTheme.colorScheme.outlineVariant
                                    )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.padding(top = 4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = step.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = if (isActive || isDone) FontWeight.Bold else FontWeight.Medium,
                                color = if (isActive || isDone) {
                                    MaterialTheme.colorScheme.onSurface
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                            if (isActive) {
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    color = TurmericCream,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "IN PROGRESS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TurmericDeepText,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = step.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (order.status == OrderStatus.COMPLETED) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    color = BananaLeafTint,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = BananaLeafGreen
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Order completed! Thank you for dining with Kerala Foods.",
                            style = MaterialTheme.typography.bodySmall,
                            color = BananaLeafGreen,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OrderReceiptCard(order: KitchenOrder) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Order Details (${order.totalItemCount} items)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))

            order.items.forEach { item ->
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${item.quantity}x ${item.dish.name}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${item.portion.label} · ${item.spiceLevel.label} Spice",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (item.specialInstructions.isNotBlank()) {
                            Text(
                                text = "Note: ${item.specialInstructions}",
                                style = MaterialTheme.typography.labelSmall,
                                color = BananaLeafGreen
                            )
                        }
                    }
                    Text(
                        text = "₹${item.lineTotal}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Item Total", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("₹${order.itemTotal}", style = MaterialTheme.typography.bodySmall)
            }
            if (order.discountAmount > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Discount (${order.promoCode ?: ""})", style = MaterialTheme.typography.bodySmall, color = BananaLeafGreen)
                    Text("-₹${order.discountAmount}", style = MaterialTheme.typography.bodySmall, color = BananaLeafGreen)
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("GST (5%)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("₹${order.gstAmount}", style = MaterialTheme.typography.bodySmall)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Grand Total", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("₹${order.grandTotal}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BananaLeafGreen)
            }
        }
    }
}
