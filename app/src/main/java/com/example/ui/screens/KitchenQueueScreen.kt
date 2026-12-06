package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SoupKitchen
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.KitchenOrder
import com.example.model.OrderStatus
import com.example.model.OrderType
import com.example.ui.KeralaFoodsUiState
import com.example.ui.theme.BananaLeafGreen
import com.example.ui.theme.BananaLeafTint
import com.example.ui.theme.SpiceMediumBg
import com.example.ui.theme.SpiceMediumColor
import com.example.ui.theme.TurmericCream
import com.example.ui.theme.TurmericDeepText
import com.example.ui.theme.TurmericGold

@Composable
fun KitchenQueueScreen(
    uiState: KeralaFoodsUiState,
    onToggleShowCompleted: (Boolean) -> Unit,
    onAdvanceOrderStatus: (String) -> Unit,
    onTrackOrder: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeOrders = uiState.orders.filter { it.status != OrderStatus.COMPLETED }
    val completedOrders = uiState.orders.filter { it.status == OrderStatus.COMPLETED }
    val visibleOrders = if (uiState.kitchenShowCompleted) completedOrders else activeOrders

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .widthIn(max = 640.dp)
                .fillMaxSize()
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = BananaLeafGreen,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.size(42.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.SoupKitchen,
                                    contentDescription = null,
                                    tint = TurmericGold,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Kitchen Order Queue",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Staff Display · Tap to advance live order status",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !uiState.kitchenShowCompleted,
                        onClick = { onToggleShowCompleted(false) },
                        label = {
                            Text(
                                text = "Active Queue (${activeOrders.size})",
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BananaLeafGreen,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("kitchen_filter_active")
                    )
                    FilterChip(
                        selected = uiState.kitchenShowCompleted,
                        onClick = { onToggleShowCompleted(true) },
                        label = {
                            Text(
                                text = "Completed (${completedOrders.size})",
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BananaLeafGreen,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("kitchen_filter_completed")
                    )
                }
            }

            if (visibleOrders.isEmpty()) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DoneAll,
                                contentDescription = null,
                                tint = BananaLeafGreen,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (uiState.kitchenShowCompleted) {
                                    "No completed orders yet"
                                } else {
                                    "All caught up in the kitchen!"
                                },
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (uiState.kitchenShowCompleted) {
                                    "Completed orders will appear here after service."
                                } else {
                                    "New orders placed from the Menu will appear here immediately."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(visibleOrders, key = { it.orderId }) { order ->
                    KitchenOrderTicketCard(
                        order = order,
                        onAdvanceStatus = { onAdvanceOrderStatus(order.orderId) },
                        onViewInTracker = { onTrackOrder(order.orderId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun KitchenOrderTicketCard(
    order: KitchenOrder,
    onAdvanceStatus: () -> Unit,
    onViewInTracker: () -> Unit
) {
    val (statusBg, statusFg) = when (order.status) {
        OrderStatus.ORDER_RECEIVED -> SpiceMediumBg to SpiceMediumColor
        OrderStatus.PREPARING -> TurmericCream to TurmericDeepText
        OrderStatus.READY -> BananaLeafTint to BananaLeafGreen
        OrderStatus.COMPLETED -> MaterialTheme.colorScheme.surfaceContainer to MaterialTheme.colorScheme.onSurfaceVariant
    }

    val typeIcon = when (order.orderType) {
        OrderType.DINE_IN -> Icons.Rounded.Restaurant
        OrderType.TAKEAWAY -> Icons.Rounded.Storefront
        OrderType.HOME_DELIVERY -> Icons.Rounded.DeliveryDining
    }
    val typeSummary = when (order.orderType) {
        OrderType.DINE_IN -> "Dine-in · ${order.tableNumber}"
        OrderType.TAKEAWAY -> "Takeaway Counter"
        OrderType.HOME_DELIVERY -> "Delivery · ${order.deliveryAddress}"
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(
            width = if (order.status == OrderStatus.ORDER_RECEIVED) 1.5.dp else 1.dp,
            color = if (order.status == OrderStatus.ORDER_RECEIVED) TurmericGold else MaterialTheme.colorScheme.outlineVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.testTag("kitchen_ticket_${order.orderId}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = order.orderId,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "• ${order.placedTimeLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = typeIcon,
                            contentDescription = null,
                            tint = BananaLeafGreen,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = typeSummary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    color = statusBg,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = order.status.customerLabel(order.orderType),
                        style = MaterialTheme.typography.labelMedium,
                        color = statusFg,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(10.dp))

            // Ticket Items
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                order.items.forEach { item ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Surface(
                            color = BananaLeafTint,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${item.quantity}x",
                                style = MaterialTheme.typography.labelLarge,
                                color = BananaLeafGreen,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.dish.name,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${item.portion.label} · ${item.spiceLevel.label} Spice",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (item.specialInstructions.isNotBlank()) {
                                Spacer(modifier = Modifier.height(3.dp))
                                Surface(
                                    color = TurmericCream,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "Chef Note: ${item.specialInstructions}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TurmericDeepText,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            val actionLabel = order.status.kitchenActionLabel(order.orderType)
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onViewInTracker,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(46.dp)
                ) {
                    Text("Track")
                }

                if (actionLabel != null) {
                    val isReceived = order.status == OrderStatus.ORDER_RECEIVED
                    Button(
                        onClick = onAdvanceStatus,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isReceived) TurmericGold else BananaLeafGreen,
                            contentColor = if (isReceived) TurmericDeepText else Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("kitchen_advance_${order.orderId}")
                    ) {
                        Text(
                            text = actionLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = if (order.status == OrderStatus.READY) {
                                Icons.Rounded.CheckCircle
                            } else {
                                Icons.AutoMirrored.Rounded.ArrowForward
                            },
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
