package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Color.White,
    primaryContainer = SoftLeafGreen,
    onPrimaryContainer = ForestGreen,
    secondary = FarmGreen,
    onSecondary = Color.White,
    secondaryContainer = SageSurface,
    onSecondaryContainer = DeepAgriGreen,
    tertiary = DeepAmber,
    onTertiary = Color.White,
    tertiaryContainer = SoftGoldContainer,
    onTertiaryContainer = DeepAmber,
    background = WarmCream,
    onBackground = CharcoalInk,
    surface = SoftCreamCard,
    onSurface = CharcoalInk,
    surfaceVariant = WarmSand,
    onSurfaceVariant = MutedOlive,
    outline = OutlineSage,
    error = AlertTerracotta,
    errorContainer = SoftAlertContainer,
    onErrorContainer = AlertTerracotta,
)

private val DarkColorScheme = darkColorScheme(
    primary = MintPrimary,
    onPrimary = ForestGreen,
    primaryContainer = DeepAgriGreen,
    onPrimaryContainer = SoftLeafGreen,
    secondary = Color(0xFFA5D6A7),
    onSecondary = Color(0xFF0A3012),
    secondaryContainer = DarkSurfaceHigh,
    onSecondaryContainer = Color(0xFFC8E6C9),
    tertiary = GoldAccentDark,
    onTertiary = Color(0xFF432C00),
    tertiaryContainer = Color(0xFF5D4000),
    onTertiaryContainer = SoftGoldContainer,
    background = DarkBg,
    onBackground = Color(0xFFEAEFEA),
    surface = DarkSurface,
    onSurface = Color(0xFFEAEFEA),
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = Color(0xFFB5C5B7),
    outline = Color(0xFF3E5241),
)

val RantaiTernakShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun RantaiTernakTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = RantaiTernakShapes,
        content = content
    )
}
