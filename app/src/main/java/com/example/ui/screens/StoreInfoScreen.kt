package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.menu.BprRestaurantInfo
import com.example.data.model.AppLanguage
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
import com.example.ui.theme.BprWhatsAppGreen
import com.example.ui.util.BprActions

@Composable
fun StoreInfoScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isOpen = remember { BprActions.isRestaurantOpenNow() }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Brand Identity Banner
        item(key = "info_banner") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(Color(0xFF280C0E), BprFlameRedDark, BprFlameRed)
                        )
                    )
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = if (isOpen) BprIncludedGreenBg else BprCharcoal.copy(alpha = 0.7f)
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

                    Text(
                        text = BprRestaurantInfo.brandName.get(language),
                        style = MaterialTheme.typography.displayLarge,
                        color = BprCreamWhite
                    )
                    Text(
                        text = BprRestaurantInfo.subtitle.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = BprBriocheGold
                    )
                    Text(
                        text = BprRestaurantInfo.tagline.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprCreamWhite.copy(alpha = 0.9f)
                    )
                }
            }
        }

        // Direct Contact Buttons
        item(key = "contact_row") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { BprActions.dialRestaurant(context) },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("info_call_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed)
                ) {
                    Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(BprRestaurantInfo.PHONE_DISPLAY, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                }

                Button(
                    onClick = {
                        val hello = if (language.isUrdu) {
                            "السلام علیکم BPR! میں مینو اور آن لائن آرڈر کے بارے میں بات کرنا چاہتا ہوں۔"
                        } else {
                            "Salam BPR! I would like to place an order / inquire about the menu."
                        }
                        BprActions.openWhatsAppOrder(context, hello)
                    },
                    modifier = Modifier
                        .weight(0.9f)
                        .height(50.dp)
                        .testTag("info_whatsapp_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BprWhatsAppGreen)
                ) {
                    Icon(
                        Icons.AutoMirrored.Rounded.Chat,
                        contentDescription = null,
                        tint = BprCharcoal,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (language.isUrdu) "واٹس ایپ" else "WhatsApp",
                        color = BprCharcoal,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        // 3 Pcs Tender Policy Card
        item(key = "transparency_card") {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = UiStrings.menuUpdateTitle(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = BprCreamWhite
                )
                NoticePillBanner(text = BprRestaurantInfo.tenderNotice.get(language))
            }
        }

        // Opening Hours Card
        item(key = "hours_card") {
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
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = BprBriocheGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = UiStrings.openingHoursTitle(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = BprCreamWhite
                        )
                    }
                    Text(
                        text = BprRestaurantInfo.weekdayHours.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprSoftAsh
                    )
                    Text(
                        text = BprRestaurantInfo.weekendHours.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprBriocheGold
                    )
                }
            }
        }

        // Location Card
        item(key = "location_card") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = BprFlameRed,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = UiStrings.locationTitle(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = BprCreamWhite
                        )
                    }
                    Text(
                        text = BprRestaurantInfo.address.get(language),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprSoftAsh
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { BprActions.openMaps(context) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("info_maps_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, BprFlameRed)
                        ) {
                            Text(UiStrings.openMapsBtn(language), color = BprFlameRed, maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = { BprActions.openAddressFeedback(context, language) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("info_copy_address_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, BprOutline)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ContentCopy,
                                contentDescription = null,
                                tint = BprCreamWhite,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(UiStrings.copyAddressBtn(language), color = BprCreamWhite, maxLines = 1)
                        }
                    }
                }
            }
        }

        // Services Grid
        item(key = "services_card") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = UiStrings.servicesTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = BprCreamWhite
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ServiceBadgeBox(
                            Icons.Rounded.ShoppingBag,
                            if (language.isUrdu) "ٹیک اوے" else "Takeaway",
                            Modifier.weight(1f)
                        )
                        ServiceBadgeBox(
                            Icons.Rounded.DeliveryDining,
                            if (language.isUrdu) "ڈیلیوری" else "Delivery",
                            Modifier.weight(1f)
                        )
                        ServiceBadgeBox(
                            Icons.Rounded.DirectionsCar,
                            if (language.isUrdu) "کار ہاپ" else "Carhop",
                            Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Social Handle Card
        item(key = "social_card") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            tint = BprBriocheGold,
                            modifier = Modifier.size(22.dp)
                        )
                        Column {
                            Text(
                                text = UiStrings.socialTitle(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = BprSoftAsh
                            )
                            Text(
                                text = "Facebook • Instagram • TikTok",
                                style = MaterialTheme.typography.bodySmall,
                                color = BprSoftAsh
                            )
                        }
                    }
                    Text(
                        text = BprRestaurantInfo.SOCIAL_HANDLE,
                        style = MaterialTheme.typography.titleSmall,
                        color = BprCreamWhite
                    )
                }
            }
        }
    }
}

@Composable
private fun ServiceBadgeBox(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = BprCharcoal,
        border = BorderStroke(1.dp, BprOutline)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = BprBriocheGold, modifier = Modifier.size(22.dp))
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = BprCreamWhite)
        }
    }
}
