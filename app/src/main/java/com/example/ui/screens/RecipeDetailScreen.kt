package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.menu.BprMenuRepository
import com.example.data.model.AppLanguage
import com.example.data.model.DetailPoint
import com.example.data.model.MenuItem
import com.example.ui.components.DishArtwork
import com.example.ui.components.LanguageTogglePill
import com.example.ui.components.NoticePillBanner
import com.example.ui.components.SpiceMeter
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCharcoal
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprExcludedCoral
import com.example.ui.theme.BprExcludedCoralBg
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprGoldContainer
import com.example.ui.theme.BprIncludedGreen
import com.example.ui.theme.BprIncludedGreenBg
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprSurfaceElevated

private enum class DetailTab { CUSTOMIZE, INGREDIENTS, HISTORY }

@Composable
fun RecipeDetailScreen(
    item: MenuItem,
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onBack: () -> Unit,
    onAddToCart: (variantKey: String, addonIds: List<String>, quantity: Int, note: String) -> Unit
) {
    BackHandler(onBack = onBack)

    var activeDetailTab by remember(item.id) { mutableStateOf(DetailTab.INGREDIENTS) }
    var isDouble by remember(item.id) { mutableStateOf(false) }
    var selectedAddons by remember(item.id) { mutableStateOf(setOf<String>()) }
    var quantity by remember(item.id) { mutableIntStateOf(1) }
    var note by remember(item.id) { mutableStateOf("") }

    val basePrice = if (isDouble && item.priceDouble != null) item.priceDouble else item.priceSingle
    val addonsTotal = selectedAddons.sumOf { id ->
        BprMenuRepository.allAddons.find { it.id == id }?.price ?: 0
    }
    val lineTotal = (basePrice + addonsTotal) * quantity

    Scaffold(
        containerColor = BprCharcoal,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            // Sticky Add-To-Cart Bar
            Surface(
                color = BprSurface,
                tonalElevation = 8.dp,
                shadowElevation = 12.dp,
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Quantity Stepper
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = BprSurfaceElevated,
                        border = BorderStroke(1.dp, BprOutline)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { if (quantity > 1) quantity-- },
                                modifier = Modifier.testTag("qty_minus_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Remove,
                                    contentDescription = "Decrease quantity",
                                    tint = BprCreamWhite
                                )
                            }
                            Text(
                                text = quantity.toString(),
                                style = MaterialTheme.typography.titleMedium,
                                color = BprCreamWhite,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                            IconButton(
                                onClick = { if (quantity < 99) quantity++ },
                                modifier = Modifier.testTag("qty_plus_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Add,
                                    contentDescription = "Increase quantity",
                                    tint = BprCreamWhite
                                )
                            }
                        }
                    }

                    Button(
                        onClick = {
                            onAddToCart(
                                if (isDouble && item.priceDouble != null) "double" else "single",
                                selectedAddons.toList(),
                                quantity,
                                note
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("detail_add_to_cart_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed)
                    ) {
                        Text(
                            text = "${UiStrings.addToCart(language)} • ${UiStrings.formatPrice(lineTotal, language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = BprCreamWhite,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Dramatic Hero Banner
            item(key = "detail_hero") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                ) {
                    DishArtwork(
                        visualType = item.visualType,
                        modifier = Modifier.fillMaxSize(),
                        iconSize = 148.dp
                    )
                    // Bottom gradient fade into charcoal background
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(92.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, BprCharcoal)
                                )
                            )
                    )
                    // Top Controls Row (Back + Language Switcher)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.clip(CircleShape),
                            shape = CircleShape,
                            color = BprCharcoal.copy(alpha = 0.72f),
                            border = BorderStroke(1.dp, BprOutline)
                        ) {
                            IconButton(
                                onClick = onBack,
                                modifier = Modifier.testTag("detail_back_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = UiStrings.backDesc(language),
                                    tint = BprCreamWhite
                                )
                            }
                        }

                        LanguageTogglePill(
                            language = language,
                            onToggle = onLanguageChange
                        )
                    }
                }
            }

            // Title, Badges & Short Intro
            item(key = "detail_title") {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (item.isTenderUpdatedTo3Pcs) BprBriocheGold else BprFlameRed
                        ) {
                            Text(
                                text = item.servingBadge.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (item.isTenderUpdatedTo3Pcs) BprCharcoal else BprCreamWhite,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = BprSoftAsh,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = UiStrings.prepMins(item.prepTimeMin, language),
                                style = MaterialTheme.typography.labelMedium,
                                color = BprSoftAsh
                            )
                        }

                        if (item.spiceLevel > 0) {
                            SpiceMeter(level = item.spiceLevel, language = language)
                        }
                    }

                    Text(
                        text = item.name.get(language),
                        style = MaterialTheme.typography.displayLarge,
                        color = BprCreamWhite
                    )

                    Text(
                        text = item.shortDescription.get(language),
                        style = MaterialTheme.typography.bodyLarge,
                        color = BprSoftAsh
                    )

                    if (item.isTenderUpdatedTo3Pcs) {
                        NoticePillBanner(
                            text = if (language.isUrdu) {
                                "واضح اطلاع: پرانے مینو پر 4 پیس لکھا تھا، مگر موجودہ سروسنگ میں پورے 3 بڑے کرسپی ٹینڈر پیس + فرائز + ڈپ ساس ملتی ہے۔"
                            } else {
                                "Serving Clarity: Although older printed menus listed 4 pcs, BPR serves 3 hearty crispy tender pieces with regular fries & dip sauce."
                            }
                        )
                    }
                }
            }

            // Segmented Tabs: In vs Not In | Recipe History | Customize
            item(key = "detail_tabs") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(BprSurface)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val tabs = listOf(
                        DetailTab.INGREDIENTS to UiStrings.tabIngredients(language),
                        DetailTab.HISTORY to UiStrings.tabHistory(language),
                        DetailTab.CUSTOMIZE to UiStrings.tabOrderCustomize(language)
                    )
                    tabs.forEach { (tab, title) ->
                        val selected = activeDetailTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (selected) BprFlameRed else Color.Transparent)
                                .clickable { activeDetailTab = tab }
                                .padding(vertical = 10.dp, horizontal = 4.dp)
                                .testTag("detail_tab_${tab.name.lowercase()}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) BprCreamWhite else BprSoftAsh,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            // Dynamic Tab Content
            item(key = "tab_content") {
                AnimatedContent(
                    targetState = activeDetailTab,
                    label = "detail_tab_switch",
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) { tab ->
                    when (tab) {
                        DetailTab.INGREDIENTS -> IngredientsClaritySection(item, language)
                        DetailTab.HISTORY -> RecipeHistorySection(item, language)
                        DetailTab.CUSTOMIZE -> CustomizeOrderSection(
                            item = item,
                            language = language,
                            isDouble = isDouble,
                            onSelectDouble = { isDouble = it },
                            selectedAddons = selectedAddons,
                            onToggleAddon = { addonId ->
                                selectedAddons = if (addonId in selectedAddons) {
                                    selectedAddons - addonId
                                } else {
                                    selectedAddons + addonId
                                }
                            },
                            note = note,
                            onNoteChange = { note = it }
                        )
                    }
                }
            }

            // Also always show compact Customize controls right underneath if viewing Ingredients or History!
            if (activeDetailTab != DetailTab.CUSTOMIZE && (item.priceDouble != null || item.supportsAddons)) {
                item(key = "quick_customize_footer") {
                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        Spacer(modifier = Modifier.height(6.dp))
                        CustomizeOrderSection(
                            item = item,
                            language = language,
                            isDouble = isDouble,
                            onSelectDouble = { isDouble = it },
                            selectedAddons = selectedAddons,
                            onToggleAddon = { addonId ->
                                selectedAddons = if (addonId in selectedAddons) {
                                    selectedAddons - addonId
                                } else {
                                    selectedAddons + addonId
                                }
                            },
                            note = note,
                            onNoteChange = { note = it }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun IngredientsClaritySection(
    item: MenuItem,
    language: AppLanguage
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // What IS Included
        DetailClarityCard(
            heading = UiStrings.whatsInsideHeading(language),
            points = item.whatsInside,
            language = language,
            isPositive = true
        )

        // What is NOT Included
        DetailClarityCard(
            heading = UiStrings.whatsNotInsideHeading(language),
            points = item.whatsNotInside,
            language = language,
            isPositive = false
        )

        // Taste & Preparation Guide
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = BprSurface),
            border = BorderStroke(1.dp, BprOutline)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Restaurant,
                        contentDescription = null,
                        tint = BprBriocheGold,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = UiStrings.prepHeading(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BprBriocheGold
                    )
                }
                Text(
                    text = item.tasteAndPrep.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = BprCreamWhite
                )
            }
        }
    }
}

@Composable
private fun DetailClarityCard(
    heading: String,
    points: List<DetailPoint>,
    language: AppLanguage,
    isPositive: Boolean
) {
    val accent = if (isPositive) BprIncludedGreen else BprExcludedCoral
    val bg = if (isPositive) BprIncludedGreenBg else BprExcludedCoralBg
    val icon = if (isPositive) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = bg),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = heading,
                    style = MaterialTheme.typography.titleSmall,
                    color = accent,
                    fontWeight = FontWeight.Bold
                )
            }

            points.forEach { point ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .padding(top = 7.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(accent)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = point.title.get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = BprCreamWhite
                        )
                        Text(
                            text = point.detail.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = BprSoftAsh
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RecipeHistorySection(
    item: MenuItem,
    language: AppLanguage
) {
    val history = item.history
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Origin & Era highlight row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BprGoldContainer),
                border = BorderStroke(1.dp, BprBriocheGold.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            tint = BprBriocheGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = UiStrings.historyOriginLabel(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = BprBriocheGold
                        )
                    }
                    Text(
                        text = history.originRegion.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BprCreamWhite
                    )
                }
            }

            Card(
                modifier = Modifier.weight(0.75f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurfaceElevated),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HistoryEdu,
                            contentDescription = null,
                            tint = BprFlameRed,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = UiStrings.historyEraLabel(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = BprFlameRed
                        )
                    }
                    Text(
                        text = history.era.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BprCreamWhite
                    )
                }
            }
        }

        // Full Culinary Origin Story
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = BprSurface),
            border = BorderStroke(1.dp, BprOutline)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = UiStrings.historyStoryTitle(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = BprCreamWhite
                )
                Text(
                    text = history.story.get(language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = BprSoftAsh
                )
            }
        }

        // BPR Signature Twist
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF281012)),
            border = BorderStroke(1.dp, BprFlameRed.copy(alpha = 0.55f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = BprBriocheGold,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = UiStrings.historyBprTwistTitle(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BprBriocheGold
                    )
                }
                Text(
                    text = history.bprTwist.get(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = BprCreamWhite
                )
            }
        }
    }
}

@Composable
private fun CustomizeOrderSection(
    item: MenuItem,
    language: AppLanguage,
    isDouble: Boolean,
    onSelectDouble: (Boolean) -> Unit,
    selectedAddons: Set<String>,
    onToggleAddon: (String) -> Unit,
    note: String,
    onNoteChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Single / Double variant selector (for Beef Burgers)
        if (item.priceDouble != null) {
            Text(
                text = UiStrings.chooseSize(language),
                style = MaterialTheme.typography.titleMedium,
                color = BprCreamWhite
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                VariantChoiceCard(
                    label = UiStrings.singleSize(language),
                    price = UiStrings.formatPrice(item.priceSingle, language),
                    selected = !isDouble,
                    onClick = { onSelectDouble(false) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("variant_single")
                )
                VariantChoiceCard(
                    label = UiStrings.doubleSize(language),
                    price = UiStrings.formatPrice(item.priceDouble, language),
                    selected = isDouble,
                    onClick = { onSelectDouble(true) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("variant_double")
                )
            }
        }

        // Official BPR Add-ons
        if (item.supportsAddons) {
            Text(
                text = UiStrings.optionalAddons(language),
                style = MaterialTheme.typography.titleMedium,
                color = BprCreamWhite
            )
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Column {
                    BprMenuRepository.allAddons.forEachIndexed { idx, addon ->
                        val checked = addon.id in selectedAddons
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onToggleAddon(addon.id) }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                .testTag("addon_${addon.id}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { onToggleAddon(addon.id) },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = BprFlameRed,
                                    uncheckedColor = BprSoftAsh
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = addon.name.get(language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BprCreamWhite
                                )
                                Text(
                                    text = addon.description.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = BprSoftAsh
                                )
                            }
                            Text(
                                text = "+${UiStrings.formatPrice(addon.price, language)}",
                                style = MaterialTheme.typography.labelLarge,
                                color = BprBriocheGold
                            )
                        }
                        if (idx < BprMenuRepository.allAddons.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .padding(horizontal = 14.dp)
                                    .background(BprOutline)
                            )
                        }
                    }
                }
            }
        }

        // Kitchen Note Input
        Text(
            text = UiStrings.specialNoteLabel(language),
            style = MaterialTheme.typography.titleSmall,
            color = BprCreamWhite
        )
        OutlinedTextField(
            value = note,
            onValueChange = onNoteChange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("detail_kitchen_note"),
            placeholder = {
                Text(
                    text = UiStrings.specialNoteHint(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = BprSoftAsh
                )
            },
            shape = RoundedCornerShape(14.dp),
            maxLines = 2,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = BprSurface,
                unfocusedContainerColor = BprSurface,
                focusedBorderColor = BprFlameRed,
                unfocusedBorderColor = BprOutline,
                focusedTextColor = BprCreamWhite,
                unfocusedTextColor = BprCreamWhite
            )
        )
    }
}

@Composable
private fun VariantChoiceCard(
    label: String,
    price: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) BprFlameRed.copy(alpha = 0.16f) else BprSurface,
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) BprFlameRed else BprOutline
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = BprCreamWhite
            )
            Text(
                text = price,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) BprBriocheGold else BprSoftAsh
            )
        }
    }
}
