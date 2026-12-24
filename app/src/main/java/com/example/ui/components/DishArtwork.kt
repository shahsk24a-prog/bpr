package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.model.DishVisualType

private data class DishPalette(
    val bgStart: Color,
    val bgEnd: Color,
    val glow: Color,
    val accent: Color
)

private fun paletteFor(type: DishVisualType): DishPalette = when (type) {
    DishVisualType.CHICKEN_TENDER -> DishPalette(Color(0xFF331C0F), Color(0xFF18120F), Color(0xFFF5A623), Color(0xFFE9A03B))
    DishVisualType.NASHVILLE_TENDER -> DishPalette(Color(0xFF471113), Color(0xFF1B0C0E), Color(0xFFE62429), Color(0xFFFF4B3E))
    DishVisualType.ASIAN_TENDER -> DishPalette(Color(0xFF3E1019), Color(0xFF1A0D12), Color(0xFFFF385C), Color(0xFFE62429))
    DishVisualType.ASIAN_WINGS -> DishPalette(Color(0xFF3A1214), Color(0xFF170D0E), Color(0xFFE62429), Color(0xFFF57C20))
    DishVisualType.PLAIN_FRIES, DishVisualType.MEAL_COMBO -> DishPalette(Color(0xFF31220D), Color(0xFF16130F), Color(0xFFF5B727), Color(0xFFFFCC4D))
    DishVisualType.CURLY_FRIES, DishVisualType.WAFFLE_FRIES -> DishPalette(Color(0xFF38200D), Color(0xFF19120D), Color(0xFFF59323), Color(0xFFFFB74D))
    DishVisualType.MASALA_FRIES -> DishPalette(Color(0xFF3B1A0D), Color(0xFF19100C), Color(0xFFEF5323), Color(0xFFF5A623))
    DishVisualType.LOADED_FRIES -> DishPalette(Color(0xFF38160F), Color(0xFF17100E), Color(0xFFE62429), Color(0xFFF5A623))
    DishVisualType.BEEF_BURGER -> DishPalette(Color(0xFF3B1316), Color(0xFF160E10), Color(0xFFE62429), Color(0xFFF5A623))
    DishVisualType.MUSHROOM_BURGER -> DishPalette(Color(0xFF2B2017), Color(0xFF151210), Color(0xFFD99B52), Color(0xFFE6B17E))
    DishVisualType.ZINGA_BURGER -> DishPalette(Color(0xFF3D1D0D), Color(0xFF18100C), Color(0xFFF97316), Color(0xFFF5A623))
    DishVisualType.NASHVILLE_ZINGA -> DishPalette(Color(0xFF4A1014), Color(0xFF1B0C0D), Color(0xFFFF2E3B), Color(0xFFF5A623))
    DishVisualType.WRAP -> DishPalette(Color(0xFF2E2212), Color(0xFF16130F), Color(0xFFF59E0B), Color(0xFF22C55E))
    DishVisualType.RED_DRAGON_RICE -> DishPalette(Color(0xFF451115), Color(0xFF180C0E), Color(0xFFFF2D3F), Color(0xFF22C55E))
    DishVisualType.KUNG_PAO_RICE -> DishPalette(Color(0xFF331D11), Color(0xFF16100C), Color(0xFFD97706), Color(0xFF84CC16))
    DishVisualType.MOROCCAN_RICE -> DishPalette(Color(0xFF3F1C0C), Color(0xFF180F0B), Color(0xFFEA580C), Color(0xFFFBBF24))
    DishVisualType.JALAPENO_RICE -> DishPalette(Color(0xFF182A1E), Color(0xFF0E1612), Color(0xFF22C55E), Color(0xFFF5F3E8))
    DishVisualType.ALFREDO_PASTA -> DishPalette(Color(0xFF2E281C), Color(0xFF151310), Color(0xFFEAD9B3), Color(0xFF4ADE80))
    DishVisualType.BPR_PASTA -> DishPalette(Color(0xFF431313), Color(0xFF190E0E), Color(0xFFEF4444), Color(0xFFF5A623))
    DishVisualType.MAC_N_CHEESE -> DishPalette(Color(0xFF3D290A), Color(0xFF19130B), Color(0xFFFACC15), Color(0xFFF59E0B))
    DishVisualType.SOFT_DRINK, DishVisualType.DRINK_CAN -> DishPalette(Color(0xFF11283B), Color(0xFF0B131B), Color(0xFF38BDF8), Color(0xFFE62429))
    DishVisualType.WATER -> DishPalette(Color(0xFF0E2C3A), Color(0xFF0B151B), Color(0xFF38BDF8), Color(0xFFE0F2FE))
}

@Composable
fun DishArtwork(
    visualType: DishVisualType,
    modifier: Modifier = Modifier,
    iconSize: Dp = 64.dp
) {
    val palette = paletteFor(visualType)
    Box(
        modifier = modifier
            .background(
                Brush.linearGradient(
                    colors = listOf(palette.bgStart, palette.bgEnd)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Subtle radial ambient glow behind dish
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(palette.glow.copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(size.width * 0.5f, size.height * 0.52f),
                    radius = minOf(size.width, size.height) * 0.65f
                ),
                center = Offset(size.width * 0.5f, size.height * 0.52f),
                radius = minOf(size.width, size.height) * 0.65f
            )
            // Decorative subtle corner ring
            drawCircle(
                color = palette.accent.copy(alpha = 0.08f),
                radius = minOf(size.width, size.height) * 0.44f,
                center = Offset(size.width * 0.5f, size.height * 0.5f),
                style = Stroke(width = 2.5f)
            )
        }

        // Crisp stylized dish vector illustration
        Canvas(modifier = Modifier.size(iconSize)) {
            val w = size.width
            val h = size.height
            when (visualType) {
                DishVisualType.CHICKEN_TENDER,
                DishVisualType.NASHVILLE_TENDER,
                DishVisualType.ASIAN_TENDER -> {
                    // 3 Crispy Tenders fanned out clearly representing 3 PCS!
                    val stripColor = when (visualType) {
                        DishVisualType.NASHVILLE_TENDER -> Color(0xFFD9261C)
                        DishVisualType.ASIAN_TENDER -> Color(0xFFB3142B)
                        else -> Color(0xFFE09F3E)
                    }
                    val crustHighlight = when (visualType) {
                        DishVisualType.NASHVILLE_TENDER -> Color(0xFFFF6B35)
                        DishVisualType.ASIAN_TENDER -> Color(0xFFFF5E78)
                        else -> Color(0xFFFFC966)
                    }
                    // Tray
                    drawRoundRect(
                        color = Color(0xFF282832),
                        topLeft = Offset(w * 0.08f, h * 0.68f),
                        size = Size(w * 0.84f, h * 0.16f),
                        cornerRadius = CornerRadius(w * 0.08f)
                    )
                    // 3 Distinct Tender Strips
                    val positions = listOf(0.18f to 0.25f, 0.40f to 0.17f, 0.62f to 0.27f)
                    positions.forEach { (x, y) ->
                        drawRoundRect(
                            color = stripColor,
                            topLeft = Offset(w * x, h * y),
                            size = Size(w * 0.20f, h * 0.48f),
                            cornerRadius = CornerRadius(w * 0.10f)
                        )
                        drawRoundRect(
                            color = crustHighlight.copy(alpha = 0.7f),
                            topLeft = Offset(w * (x + 0.04f), h * (y + 0.07f)),
                            size = Size(w * 0.07f, h * 0.24f),
                            cornerRadius = CornerRadius(w * 0.04f)
                        )
                    }
                    // Dip cup dot
                    drawCircle(color = Color(0xFFF7F5F2), radius = w * 0.09f, center = Offset(w * 0.82f, h * 0.64f))
                    drawCircle(color = Color(0xFFF5A623), radius = w * 0.06f, center = Offset(w * 0.82f, h * 0.64f))
                }

                DishVisualType.ASIAN_WINGS -> {
                    // Glazed bowl + wings silhouettes
                    val bowl = Path().apply {
                        moveTo(w * 0.14f, h * 0.56f)
                        lineTo(w * 0.86f, h * 0.56f)
                        cubicTo(w * 0.82f, h * 0.86f, w * 0.18f, h * 0.86f, w * 0.14f, h * 0.56f)
                        close()
                    }
                    drawPath(bowl, Color(0xFF1F1F26))
                    drawLine(Color(0xFFE62429), Offset(w * 0.18f, h * 0.65f), Offset(w * 0.82f, h * 0.65f), strokeWidth = w * 0.05f)
                    listOf(0.28f to 0.44f, 0.46f to 0.36f, 0.64f to 0.43f, 0.38f to 0.50f, 0.58f to 0.51f).forEach { (x, y) ->
                        drawOval(Color(0xFFC81D25), Offset(w * (x - 0.12f), h * (y - 0.09f)), Size(w * 0.24f, h * 0.18f))
                        drawCircle(Color(0xFFFFB74D), radius = w * 0.025f, center = Offset(w * x, h * y))
                    }
                }

                DishVisualType.BEEF_BURGER,
                DishVisualType.MUSHROOM_BURGER,
                DishVisualType.ZINGA_BURGER,
                DishVisualType.NASHVILLE_ZINGA -> {
                    val bunColor = if (visualType == DishVisualType.NASHVILLE_ZINGA) Color(0xFFD63230) else Color(0xFFE6A14A)
                    val pattyColor = when (visualType) {
                        DishVisualType.BEEF_BURGER, DishVisualType.MUSHROOM_BURGER -> Color(0xFF5C331E)
                        DishVisualType.NASHVILLE_ZINGA -> Color(0xFFC81D25)
                        else -> Color(0xFFE08B2B)
                    }
                    // Top dome
                    val dome = Path().apply {
                        moveTo(w * 0.16f, h * 0.45f)
                        cubicTo(w * 0.16f, h * 0.16f, w * 0.84f, h * 0.16f, w * 0.84f, h * 0.45f)
                        close()
                    }
                    drawPath(dome, bunColor)
                    // Sesame seeds
                    drawCircle(Color(0xFFFFF3DC), w * 0.028f, Offset(w * 0.38f, h * 0.30f))
                    drawCircle(Color(0xFFFFF3DC), w * 0.028f, Offset(w * 0.52f, h * 0.25f))
                    drawCircle(Color(0xFFFFF3DC), w * 0.028f, Offset(w * 0.65f, h * 0.32f))
                    // Lettuce wave
                    drawRoundRect(Color(0xFF34D399), Offset(w * 0.14f, h * 0.47f), Size(w * 0.72f, h * 0.07f), CornerRadius(w * 0.04f))
                    // Cheese melt
                    val cheese = Path().apply {
                        moveTo(w * 0.15f, h * 0.53f)
                        lineTo(w * 0.85f, h * 0.53f)
                        lineTo(w * 0.78f, h * 0.61f)
                        lineTo(w * 0.64f, h * 0.56f)
                        lineTo(w * 0.50f, h * 0.63f)
                        lineTo(w * 0.34f, h * 0.56f)
                        lineTo(w * 0.20f, h * 0.60f)
                        close()
                    }
                    drawPath(cheese, Color(0xFFF5A623))
                    // Patty
                    drawRoundRect(pattyColor, Offset(w * 0.15f, h * 0.60f), Size(w * 0.70f, h * 0.12f), CornerRadius(w * 0.06f))
                    // Mushroom spots
                    if (visualType == DishVisualType.MUSHROOM_BURGER) {
                        drawCircle(Color(0xFFD7C2AD), w * 0.045f, Offset(w * 0.34f, h * 0.56f))
                        drawCircle(Color(0xFFD7C2AD), w * 0.045f, Offset(w * 0.62f, h * 0.55f))
                    }
                    // Bottom bun
                    drawRoundRect(bunColor, Offset(w * 0.17f, h * 0.74f), Size(w * 0.66f, h * 0.11f), CornerRadius(w * 0.06f))
                }

                DishVisualType.PLAIN_FRIES,
                DishVisualType.CURLY_FRIES,
                DishVisualType.WAFFLE_FRIES,
                DishVisualType.MASALA_FRIES,
                DishVisualType.LOADED_FRIES,
                DishVisualType.MEAL_COMBO -> {
                    val fryColor = if (visualType == DishVisualType.MASALA_FRIES) Color(0xFFEF6C2B) else Color(0xFFF5B727)
                    // Fries sticks
                    listOf(0.26f, 0.36f, 0.46f, 0.56f, 0.66f).forEachIndexed { idx, x ->
                        val top = if (idx % 2 == 0) 0.18f else 0.24f
                        drawRoundRect(
                            color = fryColor,
                            topLeft = Offset(w * x, h * top),
                            size = Size(w * 0.08f, h * 0.42f),
                            cornerRadius = CornerRadius(w * 0.03f)
                        )
                    }
                    // Cup carton
                    val cup = Path().apply {
                        moveTo(w * 0.18f, h * 0.48f)
                        lineTo(w * 0.82f, h * 0.48f)
                        lineTo(w * 0.72f, h * 0.86f)
                        lineTo(w * 0.28f, h * 0.86f)
                        close()
                    }
                    drawPath(cup, Color(0xFFE62429))
                    drawRoundRect(Color(0xFFF5A623), Offset(w * 0.32f, h * 0.62f), Size(w * 0.36f, h * 0.07f), CornerRadius(w * 0.03f))
                    if (visualType == DishVisualType.LOADED_FRIES) {
                        drawCircle(Color(0xFF22C55E), w * 0.055f, Offset(w * 0.36f, h * 0.38f))
                        drawCircle(Color(0xFFF7F5F2), w * 0.05f, Offset(w * 0.52f, h * 0.34f))
                        drawCircle(Color(0xFF16A34A), w * 0.045f, Offset(w * 0.66f, h * 0.40f))
                    }
                    if (visualType == DishVisualType.MEAL_COMBO) {
                        drawRoundRect(Color(0xFF38BDF8), Offset(w * 0.70f, h * 0.30f), Size(w * 0.18f, h * 0.50f), CornerRadius(w * 0.04f))
                        drawLine(Color(0xFFF7F5F2), Offset(w * 0.79f, h * 0.14f), Offset(w * 0.79f, h * 0.30f), strokeWidth = w * 0.035f)
                    }
                }

                DishVisualType.WRAP -> {
                    // Angled toasted wrap
                    drawRoundRect(Color(0xFFE7C58A), Offset(w * 0.18f, h * 0.30f), Size(w * 0.64f, h * 0.42f), CornerRadius(w * 0.18f))
                    // Grill marks
                    drawLine(Color(0xFF8C5A2B), Offset(w * 0.34f, h * 0.36f), Offset(w * 0.42f, h * 0.66f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
                    drawLine(Color(0xFF8C5A2B), Offset(w * 0.50f, h * 0.36f), Offset(w * 0.58f, h * 0.66f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
                    // Open filling end
                    drawOval(Color(0xFF22C55E), Offset(w * 0.16f, h * 0.34f), Size(w * 0.16f, h * 0.34f))
                    drawOval(Color(0xFFE62429), Offset(w * 0.20f, h * 0.40f), Size(w * 0.10f, h * 0.20f))
                    // Red sleeve
                    drawRoundRect(Color(0xFFE62429), Offset(w * 0.52f, h * 0.30f), Size(w * 0.30f, h * 0.42f), CornerRadius(w * 0.10f))
                }

                DishVisualType.RED_DRAGON_RICE,
                DishVisualType.KUNG_PAO_RICE,
                DishVisualType.MOROCCAN_RICE,
                DishVisualType.JALAPENO_RICE -> {
                    val toppingColor = when (visualType) {
                        DishVisualType.RED_DRAGON_RICE -> Color(0xFFE62429)
                        DishVisualType.KUNG_PAO_RICE -> Color(0xFFB45309)
                        DishVisualType.MOROCCAN_RICE -> Color(0xFFEA580C)
                        else -> Color(0xFFEDE8D5)
                    }
                    // Fluffy rice dome
                    drawOval(Color(0xFFF7F5F2), Offset(w * 0.14f, h * 0.28f), Size(w * 0.72f, h * 0.38f))
                    // Sauce & crispy chicken clusters
                    drawCircle(toppingColor, w * 0.11f, Offset(w * 0.36f, h * 0.38f))
                    drawCircle(toppingColor, w * 0.12f, Offset(w * 0.54f, h * 0.34f))
                    drawCircle(toppingColor, w * 0.10f, Offset(w * 0.65f, h * 0.42f))
                    // Corn & green beans accents
                    drawCircle(Color(0xFF22C55E), w * 0.045f, Offset(w * 0.30f, h * 0.44f))
                    drawCircle(Color(0xFFFACC15), w * 0.038f, Offset(w * 0.46f, h * 0.44f))
                    drawCircle(Color(0xFF22C55E), w * 0.045f, Offset(w * 0.70f, h * 0.36f))
                    // Bowl base
                    val bowl = Path().apply {
                        moveTo(w * 0.12f, h * 0.48f)
                        lineTo(w * 0.88f, h * 0.48f)
                        cubicTo(w * 0.84f, h * 0.88f, w * 0.16f, h * 0.88f, w * 0.12f, h * 0.48f)
                        close()
                    }
                    drawPath(bowl, Color(0xFF1A1A22))
                    drawLine(Color(0xFFF5A623), Offset(w * 0.17f, h * 0.62f), Offset(w * 0.83f, h * 0.62f), strokeWidth = w * 0.05f)
                }

                DishVisualType.ALFREDO_PASTA,
                DishVisualType.BPR_PASTA,
                DishVisualType.MAC_N_CHEESE -> {
                    val sauceColor = when (visualType) {
                        DishVisualType.ALFREDO_PASTA -> Color(0xFFF4EBD2)
                        DishVisualType.BPR_PASTA -> Color(0xFFEF5335)
                        else -> Color(0xFFFACC15)
                    }
                    // Creamy swirl mound
                    drawOval(sauceColor, Offset(w * 0.15f, h * 0.30f), Size(w * 0.70f, h * 0.36f))
                    // Penne/macaroni highlights
                    drawLine(Color(0xFFD99B26), Offset(w * 0.28f, h * 0.42f), Offset(w * 0.42f, h * 0.34f), strokeWidth = w * 0.07f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFD99B26), Offset(w * 0.50f, h * 0.38f), Offset(w * 0.64f, h * 0.32f), strokeWidth = w * 0.07f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFE07A2E), Offset(w * 0.40f, h * 0.46f), Offset(w * 0.58f, h * 0.46f), strokeWidth = w * 0.07f, cap = StrokeCap.Round)
                    // Garnish dots
                    val garnish = if (visualType == DishVisualType.BPR_PASTA) Color(0xFFB91C1C) else Color(0xFF22C55E)
                    drawCircle(garnish, w * 0.036f, Offset(w * 0.48f, h * 0.30f))
                    drawCircle(garnish, w * 0.032f, Offset(w * 0.68f, h * 0.40f))
                    // Black BPR bowl
                    val bowl = Path().apply {
                        moveTo(w * 0.12f, h * 0.50f)
                        lineTo(w * 0.88f, h * 0.50f)
                        cubicTo(w * 0.82f, h * 0.88f, w * 0.18f, h * 0.88f, w * 0.12f, h * 0.50f)
                        close()
                    }
                    drawPath(bowl, Color(0xFF1F1F27))
                    drawLine(Color(0xFFE62429), Offset(w * 0.18f, h * 0.64f), Offset(w * 0.82f, h * 0.64f), strokeWidth = w * 0.05f)
                }

                DishVisualType.SOFT_DRINK -> {
                    // Cup + straw
                    drawLine(Color(0xFFE62429), Offset(w * 0.56f, h * 0.12f), Offset(w * 0.48f, h * 0.32f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
                    val cup = Path().apply {
                        moveTo(w * 0.28f, h * 0.30f)
                        lineTo(w * 0.72f, h * 0.30f)
                        lineTo(w * 0.65f, h * 0.84f)
                        lineTo(w * 0.35f, h * 0.84f)
                        close()
                    }
                    drawPath(cup, Color(0xFFE62429))
                    drawRoundRect(Color(0xFFF7F5F2), Offset(w * 0.25f, h * 0.26f), Size(w * 0.50f, h * 0.07f), CornerRadius(w * 0.03f))
                    drawCircle(Color(0xFFF7F5F2).copy(alpha = 0.35f), w * 0.06f, Offset(w * 0.45f, h * 0.54f))
                }

                DishVisualType.DRINK_CAN -> {
                    drawRoundRect(Color(0xFF2563EB), Offset(w * 0.28f, h * 0.20f), Size(w * 0.44f, h * 0.64f), CornerRadius(w * 0.08f))
                    drawRoundRect(Color(0xFFE2E8F0), Offset(w * 0.30f, h * 0.17f), Size(w * 0.40f, h * 0.07f), CornerRadius(w * 0.04f))
                    drawLine(Color(0xFFE62429), Offset(w * 0.28f, h * 0.48f), Offset(w * 0.72f, h * 0.40f), strokeWidth = w * 0.11f)
                    drawCircle(Color(0xFFF7F5F2).copy(alpha = 0.4f), w * 0.045f, Offset(w * 0.40f, h * 0.68f))
                }

                DishVisualType.WATER -> {
                    drawRoundRect(Color(0xFFE0F2FE), Offset(w * 0.40f, h * 0.14f), Size(w * 0.20f, h * 0.08f), CornerRadius(w * 0.02f))
                    drawRoundRect(Color(0xFF0EA5E9), Offset(w * 0.40f, h * 0.10f), Size(w * 0.20f, h * 0.06f), CornerRadius(w * 0.02f))
                    drawRoundRect(Color(0xFF7DD3FC).copy(alpha = 0.85f), Offset(w * 0.30f, h * 0.22f), Size(w * 0.40f, h * 0.64f), CornerRadius(w * 0.12f))
                    drawRoundRect(Color(0xFF0284C7), Offset(w * 0.30f, h * 0.46f), Size(w * 0.40f, h * 0.16f), CornerRadius(w * 0.02f))
                }
            }
        }
    }
}
