package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.DishArtworkType
import com.example.model.DishVisual
import com.example.model.SpiceLevel
import com.example.ui.theme.BananaLeafGreen
import com.example.ui.theme.NonVegIndicatorRed
import com.example.ui.theme.SpiceHotBg
import com.example.ui.theme.SpiceHotColor
import com.example.ui.theme.SpiceMediumBg
import com.example.ui.theme.SpiceMediumColor
import com.example.ui.theme.SpiceMildBg
import com.example.ui.theme.SpiceMildColor
import com.example.ui.theme.TurmericGold
import com.example.ui.theme.VegIndicatorGreen

@Composable
fun DishVisualThumbnail(
    visual: DishVisual,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    when (visual) {
        is DishVisual.Photo -> {
            Image(
                painter = painterResource(id = visual.resId),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
        }
        is DishVisual.Illustrated -> {
            DishArtworkCanvas(
                artworkType = visual.artworkType,
                modifier = modifier
            )
        }
    }
}

@Composable
fun DishArtworkCanvas(
    artworkType: DishArtworkType,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        when (artworkType) {
            DishArtworkType.PAZHAM_PORI -> {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF215D36), Color(0xFF153E23))
                    )
                )
                // Banana leaf subtle ribs
                for (i in 1..4) {
                    val y = h * (0.2f * i)
                    drawLine(
                        color = Color(0x28A7E2B8),
                        start = Offset(0f, y),
                        end = Offset(w, y - h * 0.08f),
                        strokeWidth = 2f
                    )
                }
                // Three golden crescent banana fritters
                val offsets = listOf(
                    Offset(w * 0.28f, h * 0.56f),
                    Offset(w * 0.52f, h * 0.44f),
                    Offset(w * 0.68f, h * 0.62f)
                )
                offsets.forEachIndexed { idx, center ->
                    drawRoundRect(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFFF6C244), Color(0xFFD98719))
                        ),
                        topLeft = Offset(center.x - w * 0.19f, center.y - h * 0.11f),
                        size = Size(w * 0.38f, h * 0.22f),
                        cornerRadius = CornerRadius(h * 0.11f, h * 0.11f)
                    )
                    drawRoundRect(
                        color = Color(0x45FFF6D6),
                        topLeft = Offset(center.x - w * 0.14f, center.y - h * 0.07f),
                        size = Size(w * 0.24f, h * 0.06f),
                        cornerRadius = CornerRadius(h * 0.03f, h * 0.03f)
                    )
                    if (idx == 1) {
                        drawCircle(
                            color = Color(0xFF703B09),
                            radius = w * 0.015f,
                            center = Offset(center.x + w * 0.05f, center.y)
                        )
                    }
                }
            }

            DishArtworkType.SULAIMANI_TEA -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFDF3DC), Color(0xFFF4DFB4))
                    )
                )
                // Brass saucer
                drawOval(
                    color = Color(0xFFC28E2B),
                    topLeft = Offset(w * 0.22f, h * 0.72f),
                    size = Size(w * 0.56f, h * 0.14f)
                )
                // Glass cup
                val glassPath = Path().apply {
                    moveTo(w * 0.34f, h * 0.28f)
                    lineTo(w * 0.66f, h * 0.28f)
                    lineTo(w * 0.61f, h * 0.77f)
                    lineTo(w * 0.39f, h * 0.77f)
                    close()
                }
                drawPath(
                    path = glassPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFE07D1E), Color(0xFF8C3B0C))
                    )
                )
                drawPath(
                    path = glassPath,
                    color = Color(0x66FFFFFF),
                    style = Stroke(width = 3f)
                )
                // Lime slice & cardamom pod
                drawCircle(
                    color = Color(0xFFD9C53B),
                    radius = w * 0.08f,
                    center = Offset(w * 0.63f, h * 0.30f)
                )
                drawCircle(
                    color = Color(0xFF3E7A3E),
                    radius = w * 0.045f,
                    center = Offset(w * 0.44f, h * 0.38f)
                )
                // Steam curls
                for (i in 0..1) {
                    val sx = w * (0.44f + i * 0.12f)
                    val steam = Path().apply {
                        moveTo(sx, h * 0.22f)
                        quadraticTo(sx - w * 0.04f, h * 0.15f, sx + w * 0.02f, h * 0.09f)
                    }
                    drawPath(steam, color = Color(0x889D7A48), style = Stroke(width = 3f, cap = StrokeCap.Round))
                }
            }

            DishArtworkType.PRAWN_ROAST -> {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF3B1A12), Color(0xFF5D2516))
                    )
                )
                // Clay chatti rim
                drawCircle(
                    color = Color(0xFF8A3E24),
                    radius = minOf(w, h) * 0.38f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                drawCircle(
                    color = Color(0xFFB5371E),
                    radius = minOf(w, h) * 0.32f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                // Prawns & curry leaves
                val prawnCenters = listOf(
                    Offset(w * 0.40f, h * 0.43f),
                    Offset(w * 0.58f, h * 0.47f),
                    Offset(w * 0.48f, h * 0.61f)
                )
                prawnCenters.forEach { c ->
                    drawArc(
                        color = Color(0xFFF48C56),
                        startAngle = 20f,
                        sweepAngle = 220f,
                        useCenter = false,
                        topLeft = Offset(c.x - w * 0.09f, c.y - h * 0.09f),
                        size = Size(w * 0.18f, h * 0.18f),
                        style = Stroke(width = minOf(w, h) * 0.08f, cap = StrokeCap.Round)
                    )
                }
                drawOval(
                    color = Color(0xFF287233),
                    topLeft = Offset(w * 0.47f, h * 0.45f),
                    size = Size(w * 0.09f, h * 0.05f)
                )
            }

            DishArtworkType.PAROTTA_EGG -> {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFF6ECDA), Color(0xFFE7D3B3))
                    )
                )
                // Flaky parotta swirl
                drawCircle(
                    color = Color(0xFFE7BA73),
                    radius = minOf(w, h) * 0.25f,
                    center = Offset(w * 0.36f, h * 0.52f)
                )
                drawCircle(
                    color = Color(0xFFB57A34),
                    radius = minOf(w, h) * 0.17f,
                    center = Offset(w * 0.36f, h * 0.52f),
                    style = Stroke(width = 3f)
                )
                // Egg roast bowl
                drawCircle(
                    color = Color(0xFFA83E20),
                    radius = minOf(w, h) * 0.23f,
                    center = Offset(w * 0.67f, h * 0.50f)
                )
                drawOval(
                    color = Color.White,
                    topLeft = Offset(w * 0.60f, h * 0.42f),
                    size = Size(w * 0.14f, h * 0.16f)
                )
                drawCircle(
                    color = Color(0xFFF0B429),
                    radius = minOf(w, h) * 0.05f,
                    center = Offset(w * 0.67f, h * 0.50f)
                )
            }

            DishArtworkType.UZHUNNU_VADA -> {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFF255C37), Color(0xFF1A4227))
                    )
                )
                // Crispy lentil vadas
                val vadas = listOf(
                    Offset(w * 0.38f, h * 0.54f),
                    Offset(w * 0.58f, h * 0.42f)
                )
                vadas.forEach { c ->
                    drawCircle(
                        color = Color(0xFFD3842B),
                        radius = minOf(w, h) * 0.19f,
                        center = c
                    )
                    drawCircle(
                        color = Color(0xFF215331),
                        radius = minOf(w, h) * 0.06f,
                        center = c
                    )
                }
                // Coconut chutney cup
                drawCircle(
                    color = Color(0xFFF6F4EE),
                    radius = minOf(w, h) * 0.14f,
                    center = Offset(w * 0.70f, h * 0.67f)
                )
            }

            DishArtworkType.SAMBHARAM -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFEAF3EC), Color(0xFFD0E5D5))
                    )
                )
                // Terracotta matka glass
                drawRoundRect(
                    color = Color(0xFFB35D38),
                    topLeft = Offset(w * 0.34f, h * 0.24f),
                    size = Size(w * 0.32f, h * 0.54f),
                    cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
                )
                // Creamy spiced buttermilk top
                drawOval(
                    color = Color(0xFFFAF7EE),
                    topLeft = Offset(w * 0.36f, h * 0.21f),
                    size = Size(w * 0.28f, h * 0.10f)
                )
                // Curry leaf & chilli dot
                drawOval(
                    color = Color(0xFF2C7A3F),
                    topLeft = Offset(w * 0.45f, h * 0.23f),
                    size = Size(w * 0.08f, h * 0.05f)
                )
            }
        }
    }
}

@Composable
fun DietaryIndicatorBadge(
    isVeg: Boolean,
    modifier: Modifier = Modifier
) {
    val color = if (isVeg) VegIndicatorGreen else NonVegIndicatorRed
    val label = if (isVeg) "Veg" else "Non-Veg"
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(16.dp)
            .border(1.5.dp, color, RoundedCornerShape(4.dp))
            .padding(3.dp)
    ) {
        if (isVeg) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(color)
            )
        } else {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val triangle = Path().apply {
                    moveTo(size.width / 2f, 0f)
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(triangle, color = color)
            }
        }
    }
    Spacer(modifier = Modifier.width(4.dp))
    Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = color,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
fun SpiceLevelPill(
    spiceLevel: SpiceLevel,
    modifier: Modifier = Modifier
) {
    val (bg, fg, flames) = when (spiceLevel) {
        SpiceLevel.MILD -> Triple(SpiceMildBg, SpiceMildColor, 1)
        SpiceLevel.MEDIUM -> Triple(SpiceMediumBg, SpiceMediumColor, 2)
        SpiceLevel.SPICY -> Triple(SpiceHotBg, SpiceHotColor, 3)
    }

    Surface(
        color = bg,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            repeat(flames) {
                Icon(
                    imageVector = Icons.Rounded.LocalFireDepartment,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(12.dp)
                )
            }
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = spiceLevel.label,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun DeliveryPickupToggle(
    isDelivery: Boolean,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(3.dp)
        ) {
            ToggleSegment(
                label = "Delivery",
                icon = Icons.Rounded.DeliveryDining,
                selected = isDelivery,
                onClick = { onToggle(true) },
                testTag = "toggle_delivery"
            )
            ToggleSegment(
                label = "Pickup",
                icon = Icons.Rounded.Storefront,
                selected = !isDelivery,
                onClick = { onToggle(false) },
                testTag = "toggle_pickup"
            )
        }
    }
}

@Composable
private fun ToggleSegment(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) BananaLeafGreen else Color.Transparent,
        animationSpec = tween(200),
        label = "toggle_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(200),
        label = "toggle_fg"
    )

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .clickable(onClick = onClick)
            .testTag(testTag)
            .padding(horizontal = 10.dp, vertical = 7.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(15.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = contentColor,
            maxLines = 1
        )
    }
}

@Composable
fun FloatingCartBar(
    itemCount: Int,
    subtotal: Int,
    onViewCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = BananaLeafGreen,
        contentColor = Color.White,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onViewCart)
            .testTag("floating_cart_bar")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = TurmericGold,
                    contentColor = Color(0xFF231900),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ShoppingBag,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "$itemCount ${if (itemCount == 1) "Item" else "Items"}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "₹$subtotal",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Plus 5% GST at checkout",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFD7EFE0),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    text = "View Cart",
                    style = MaterialTheme.typography.labelLarge,
                    color = TurmericGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open cart",
                    tint = TurmericGold,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
