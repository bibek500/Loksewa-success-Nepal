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

private val LoksewaLightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = Color.White,
    primaryContainer = IceBlueContainer,
    onPrimaryContainer = NavyDeep,
    secondary = NavyDeep,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0E7FF),
    onSecondaryContainer = NavyDeep,
    tertiary = GoldAccent,
    onTertiary = Color.White,
    tertiaryContainer = GoldSoft,
    onTertiaryContainer = Color(0xFF78350F),
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF8FAFC),
    surfaceContainer = Color(0xFFF1F5F9),
    surfaceContainerHigh = Color(0xFFE2E8F0),
    outline = SlateBorder,
    outlineVariant = Color(0xFFCBD5E1),
    error = CrimsonError,
    onError = Color.White,
    errorContainer = CrimsonSoft,
    onErrorContainer = Color(0xFF7F1D1D),
)

private val LoksewaDarkColorScheme = darkColorScheme(
    primary = SkyBlue,
    onPrimary = NavyDeep,
    primaryContainer = Color(0xFF1E3A8A),
    onPrimaryContainer = Color(0xFFDBEAFE),
    secondary = Color(0xFF93C5FD),
    onSecondary = NavyDeep,
    secondaryContainer = NavyContainerHighDark,
    onSecondaryContainer = Color(0xFFE0F2FE),
    tertiary = GoldBright,
    onTertiary = Color(0xFF451A03),
    tertiaryContainer = Color(0xFF78350F),
    onTertiaryContainer = GoldSoft,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = Color(0xFF050D17),
    surfaceContainerLow = DarkSurface,
    surfaceContainer = NavyContainerDark,
    surfaceContainerHigh = NavyContainerHighDark,
    outline = SlateBorderDark,
    outlineVariant = Color(0xFF334E6D),
    error = CrimsonDark,
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = CrimsonSoft,
)

val LoksewaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun LoksewaSuccessTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isNepali: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) LoksewaDarkColorScheme else LoksewaLightColorScheme
    val typography = buildLoksewaTypography(isNepali)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = LoksewaShapes,
        content = content
    )
}
