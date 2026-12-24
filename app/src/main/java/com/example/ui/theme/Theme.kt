package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage

private val BprDarkColorScheme = darkColorScheme(
    primary = BprFlameRed,
    onPrimary = BprCreamWhite,
    primaryContainer = BprFlameRedContainer,
    onPrimaryContainer = BprCreamWhite,
    secondary = BprBriocheGold,
    onSecondary = BprCharcoal,
    secondaryContainer = BprGoldContainer,
    onSecondaryContainer = BprBriocheGoldSoft,
    tertiary = BprIncludedGreen,
    onTertiary = BprCharcoal,
    background = BprCharcoal,
    onBackground = BprCreamWhite,
    surface = BprSurface,
    onSurface = BprCreamWhite,
    surfaceVariant = BprSurfaceElevated,
    onSurfaceVariant = BprSoftAsh,
    outline = BprOutline,
    outlineVariant = BprOutlineSoft
)

private val BprShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BprTheme(
    language: AppLanguage = AppLanguage.ENGLISH,
    content: @Composable () -> Unit
) {
    val direction = if (language.isUrdu) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        MaterialTheme(
            colorScheme = BprDarkColorScheme,
            typography = bprTypography(language),
            shapes = BprShapes,
            content = content
        )
    }
}
