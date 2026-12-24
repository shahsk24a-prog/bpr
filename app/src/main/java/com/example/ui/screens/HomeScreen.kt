package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.menu.BprMenuRepository
import com.example.data.menu.BprRestaurantInfo
import com.example.data.model.AppLanguage
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.ui.components.DishArtwork
import com.example.ui.components.MenuDishCard
import com.example.ui.components.NoticePillBanner
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCharcoal
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprFlameRedDark
import com.example.ui.theme.BprIncludedGreen
import com.example.ui.theme.BprIncludedGreenBg
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprSurfaceElevated
import com.example.ui.util.BprActions

@Composable
fun HomeScreen(
    language: AppLanguage,
    selectedCategory: MenuCategory,
    searchQuery: String,
    spicyOnly: Boolean,
    filteredItems: List<MenuItem>,
    onSelectCategory: (MenuCategory) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleSpicy: () -> Unit,
    onClearFilters: () -> Unit,
    onOpenDish: (MenuItem) -> Unit,
    onQuickAdd: (MenuItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val isOpen = remember { BprActions.isRestaurantOpenNow() }
    val popular = remember { BprMenuRepository.popularItems }
    val showPopular = selectedCategory == MenuCategory.ALL && searchQuery.isBlank() && !spicyOnly

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 8.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hero Banner
        item(key = "hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF280C0E), BprFlameRedDark, BprFlameRed)
                        )
                    )
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = if (isOpen) BprIncludedGreenBg else BprCharcoal.copy(alpha = 0.65f),
                            border = BorderStroke(
                                1.dp,
                                if (isOpen) BprIncludedGreen.copy(alpha = 0.6f) else BprOutline
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(if (isOpen) BprIncludedGreen else BprFlameRed)
                                )
                                Text(
                                    text = if (isOpen) UiStrings.openNow(language) else UiStrings.closedNow(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isOpen) BprIncludedGreen else BprCreamWhite
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = BprBriocheGold
                        ) {
                            Text(
                                text = UiStrings.heroBadge3Pcs(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = BprCharcoal,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = BprRestaurantInfo.tagline.get(language),
                        style = MaterialTheme.typography.displayLarge,
                        color = BprCreamWhite
                    )
                    Text(
                        text = UiStrings.heroSubtitle(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprCreamWhite.copy(alpha = 0.9f)
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HeroServiceChip(Icons.Rounded.ShoppingBag, if (language.isUrdu) "ٹیک اوے" else "Takeaway")
                        HeroServiceChip(Icons.Rounded.DeliveryDining, if (language.isUrdu) "ڈیلیوری" else "Delivery")
                        HeroServiceChip(Icons.Rounded.DirectionsCar, if (language.isUrdu) "کار ہاپ" else "Carhop")
                    }
                }
            }
        }

        // Tender 3-Pcs Transparency Note
        item(key = "tender_notice") {
            NoticePillBanner(
                text = BprRestaurantInfo.tenderNotice.get(language),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Search + Spicy Filter Row
        item(key = "search") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("menu_search_input"),
                    placeholder = {
                        Text(
                            text = UiStrings.searchHint(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = BprSoftAsh,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = BprSoftAsh
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = UiStrings.clearFilters(language),
                                    tint = BprSoftAsh
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BprSurface,
                        unfocusedContainerColor = BprSurface,
                        focusedBorderColor = BprFlameRed,
                        unfocusedBorderColor = BprOutline,
                        focusedTextColor = BprCreamWhite,
                        unfocusedTextColor = BprCreamWhite,
                        cursorColor = BprFlameRed
                    )
                )

                Surface(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .height(54.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(onClick = onToggleSpicy)
                        .testTag("spicy_filter_toggle"),
                    shape = RoundedCornerShape(16.dp),
                    color = if (spicyOnly) BprFlameRed else BprSurface,
                    border = BorderStroke(1.dp, if (spicyOnly) BprFlameRed else BprOutline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = UiStrings.spicyFilter(language),
                            tint = if (spicyOnly) BprCreamWhite else BprFlameRed,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = UiStrings.spicyFilter(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = BprCreamWhite
                        )
                    }
                }
            }
        }

        // Category Pills
        item(key = "categories") {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(MenuCategory.entries, key = { it.id }) { cat ->
                    val selected = cat == selectedCategory
                    Surface(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50.dp))
                            .clickable { onSelectCategory(cat) }
                            .testTag("category_chip_${cat.id}"),
                        shape = RoundedCornerShape(50.dp),
                        color = if (selected) BprFlameRed else BprSurfaceElevated,
                        border = BorderStroke(1.dp, if (selected) BprFlameRed else BprOutline)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = cat.shortTitle.get(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) BprCreamWhite else BprSoftAsh
                            )
                        }
                    }
                }
            }
        }

        // Crowd Favorites horizontal spotlight
        if (showPopular) {
            item(key = "popular_header") {
                Text(
                    text = UiStrings.popularTitle(language),
                    style = MaterialTheme.typography.headlineSmall,
                    color = BprCreamWhite,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
            item(key = "popular_row") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(popular, key = { "pop_${it.id}" }) { dish ->
                        PopularSpotlightCard(
                            item = dish,
                            language = language,
                            onClick = { onOpenDish(dish) }
                        )
                    }
                }
            }
        }

        // Menu List Section Header
        item(key = "list_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = selectedCategory.title.get(language),
                    style = MaterialTheme.typography.headlineSmall,
                    color = BprCreamWhite
                )
                Text(
                    text = "${filteredItems.size} ${UiStrings.allDishes(language)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = BprBriocheGold
                )
            }
        }

        if (filteredItems.isEmpty()) {
            item(key = "empty_search") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SearchOff,
                        contentDescription = null,
                        tint = BprSoftAsh,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = UiStrings.noResultsTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = BprCreamWhite
                    )
                    Text(
                        text = UiStrings.noResultsDesc(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprSoftAsh
                    )
                    Button(
                        onClick = onClearFilters,
                        colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed)
                    ) {
                        Text(UiStrings.clearFilters(language))
                    }
                }
            }
        } else {
            items(filteredItems, key = { it.id }) { item ->
                MenuDishCard(
                    item = item,
                    language = language,
                    onOpenDetail = { onOpenDish(item) },
                    onQuickAdd = { onQuickAdd(item) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun HeroServiceChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BprBriocheGold,
            modifier = Modifier.size(15.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = BprCreamWhite
        )
    }
}

@Composable
private fun PopularSpotlightCard(
    item: MenuItem,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(164.dp)
            .clickable(onClick = onClick)
            .testTag("popular_card_${item.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = BprSurface),
        border = BorderStroke(1.dp, BprOutline)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(106.dp)
            ) {
                DishArtwork(
                    visualType = item.visualType,
                    modifier = Modifier.fillMaxSize(),
                    iconSize = 72.dp
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = if (item.isTenderUpdatedTo3Pcs) BprBriocheGold else BprCharcoal.copy(alpha = 0.8f)
                ) {
                    Text(
                        text = item.servingBadge.get(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (item.isTenderUpdatedTo3Pcs) BprCharcoal else BprCreamWhite,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        maxLines = 1
                    )
                }
            }
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = item.name.get(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = BprCreamWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = UiStrings.formatPrice(item.priceSingle, language),
                    style = MaterialTheme.typography.labelLarge,
                    color = BprBriocheGold,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
