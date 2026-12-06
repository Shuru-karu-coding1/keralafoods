package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val KeralaLightColorScheme = lightColorScheme(
    primary = BananaLeafGreen,
    onPrimary = Color.White,
    primaryContainer = BananaLeafTint,
    onPrimaryContainer = BananaLeafGreenDark,
    secondary = TurmericGold,
    onSecondary = TurmericDeepText,
    secondaryContainer = TurmericCream,
    onSecondaryContainer = TurmericDeepText,
    tertiary = MalabarSpiceTerracotta,
    onTertiary = Color.White,
    tertiaryContainer = MalabarSpiceTint,
    onTertiaryContainer = MalabarSpiceDarkText,
    background = WarmCreamBg,
    onBackground = BotanicalCharcoal,
    surface = WarmCreamBg,
    onSurface = BotanicalCharcoal,
    surfaceVariant = WarmSurfaceMuted,
    onSurfaceVariant = BotanicalMuted,
    surfaceContainerLowest = WarmSurfaceCard,
    surfaceContainerLow = WarmSurfaceLow,
    surfaceContainer = WarmSurfaceMuted,
    surfaceContainerHigh = Color(0xFFE3DDD1),
    outline = WarmOutline,
    outlineVariant = WarmOutlineSubtle,
    error = Color(0xFFB3261E),
    onError = Color.White
)

private val KeralaDarkColorScheme = darkColorScheme(
    primary = BananaLeafLight,
    onPrimary = Color(0xFF072111),
    primaryContainer = BananaLeafGreen,
    onPrimaryContainer = BananaLeafTint,
    secondary = TurmericGoldBright,
    onSecondary = Color(0xFF2B1D00),
    secondaryContainer = Color(0xFF523B00),
    onSecondaryContainer = TurmericCream,
    tertiary = Color(0xFFFFB59D),
    onTertiary = Color(0xFF561E09),
    tertiaryContainer = Color(0xFF7B3116),
    onTertiaryContainer = MalabarSpiceTint,
    background = DarkForestBg,
    onBackground = Color(0xFFEAECE6),
    surface = DarkForestSurface,
    onSurface = Color(0xFFEAECE6),
    surfaceVariant = DarkForestCard,
    onSurfaceVariant = Color(0xFFB7C3B9),
    surfaceContainerLowest = Color(0xFF0C140F),
    surfaceContainerLow = DarkForestSurface,
    surfaceContainer = DarkForestCard,
    surfaceContainerHigh = Color(0xFF25372B),
    outline = DarkForestOutline,
    outlineVariant = Color(0xFF26382B)
)

val KeralaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KeralaFoodsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> KeralaDarkColorScheme
        else -> KeralaLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KeralaFoodsTypography,
        shapes = KeralaShapes,
        content = content
    )
}
