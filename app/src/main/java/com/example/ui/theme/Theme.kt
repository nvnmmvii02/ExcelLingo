package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ExcelLingoColorScheme = lightColorScheme(
    primary = ExcelGreen,
    onPrimary = Color.White,
    primaryContainer = ExcelGreenLight,
    onPrimaryContainer = ExcelGreenDark,
    secondary = DuoBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE0F2FE),
    onSecondaryContainer = Color(0xFF0369A1),
    tertiary = DuoGold,
    onTertiary = Color(0xFF451A03),
    background = SurfaceBackground,
    onBackground = SlateText,
    surface = SurfaceCard,
    onSurface = SlateText,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = SlateMuted,
    outline = SlateBorder,
    error = DuoRed,
    onError = Color.White
)

private val ExcelLingoShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ExcelLingoTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ExcelLingoColorScheme,
        typography = Typography,
        shapes = ExcelLingoShapes,
        content = content
    )
}
