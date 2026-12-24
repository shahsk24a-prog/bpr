package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.MenuItem
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCharcoal
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprGoldContainer
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprSurfaceElevated

@Composable
fun LanguageTogglePill(
    language: AppLanguage,
    onToggle: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.testTag("language_toggle_pill"),
        shape = RoundedCornerShape(50.dp),
        color = BprSurfaceElevated,
        border = BorderStroke(1.dp, BprOutline)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 3.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppLanguage.entries.forEach { option ->
                val selected = option == language
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(50.dp))
                        .background(if (selected) BprFlameRed else Color.Transparent)
                        .clickable { onToggle(option) }
                        .padding(horizontal = 11.dp, vertical = 6.dp)
                        .testTag("lang_option_${option.code}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = option.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (selected) BprCreamWhite else BprSoftAsh,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun SpiceMeter(
    level: Int,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    if (level <= 0) return
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        val count = level.coerceIn(1, 4)
        repeat(count) {
            Icon(
                imageVector = Icons.Rounded.LocalFireDepartment,
                contentDescription = UiStrings.spiceLabel(level, language),
                tint = if (level >= 3) BprFlameRed else BprBriocheGold,
                modifier = Modifier.size(13.dp)
            )
        }
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = UiStrings.spiceLabel(level, language),
            style = MaterialTheme.typography.labelSmall,
            color = if (level >= 3) BprFlameRed else BprBriocheGold
        )
    }
}

@Composable
fun MenuDishCard(
    item: MenuItem,
    language: AppLanguage,
    onOpenDetail: () -> Unit,
    onQuickAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenDetail)
            .testTag("menu_card_${item.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = BprSurface),
        border = BorderStroke(
            width = 1.dp,
            color = if (item.isTenderUpdatedTo3Pcs) BprBriocheGold.copy(alpha = 0.45f) else BprOutline
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                DishArtwork(
                    visualType = item.visualType,
                    modifier = Modifier.matchParentSize(),
                    iconSize = 68.dp
                )
                // Serving badge pill overlaid at top
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = if (item.isTenderUpdatedTo3Pcs) BprBriocheGold else BprCharcoal.copy(alpha = 0.85f)
                ) {
                    Text(
                        text = item.servingBadge.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (item.isTenderUpdatedTo3Pcs) BprCharcoal else BprCreamWhite,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = item.name.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = BprCreamWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = item.shortDescription.get(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = BprSoftAsh,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (item.spiceLevel > 0) {
                        SpiceMeter(level = item.spiceLevel, language = language)
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = BprSoftAsh,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = UiStrings.prepMins(item.prepTimeMin, language),
                                style = MaterialTheme.typography.labelSmall,
                                color = BprSoftAsh
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HistoryEdu,
                            contentDescription = null,
                            tint = BprBriocheGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = if (language.isUrdu) "تاریخ" else "Story",
                            style = MaterialTheme.typography.labelSmall,
                            color = BprBriocheGold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = if (item.priceDouble != null) {
                                "${UiStrings.formatPrice(item.priceSingle, language)} / ${item.priceDouble}"
                            } else {
                                UiStrings.formatPrice(item.priceSingle, language)
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = BprBriocheGold,
                            fontWeight = FontWeight.Bold
                        )
                        if (item.priceDouble != null) {
                            Text(
                                text = if (language.isUrdu) "سنگل / ڈبل" else "Single / Double",
                                style = MaterialTheme.typography.labelSmall,
                                color = BprSoftAsh
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(CircleShape)
                            .clickable(onClick = onQuickAdd)
                            .testTag("quick_add_${item.id}"),
                        shape = CircleShape,
                        color = BprFlameRed
                    ) {
                        Box(
                            modifier = Modifier.size(36.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = UiStrings.addToCart(language),
                                tint = BprCreamWhite,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NoticePillBanner(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = BprGoldContainer,
        border = BorderStroke(1.dp, BprBriocheGold.copy(alpha = 0.4f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = BprBriocheGold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
        )
    }
}
