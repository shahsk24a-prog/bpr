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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.ShoppingCartCheckout
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.CartItemEntity
import com.example.data.menu.BprMenuRepository
import com.example.data.model.AppLanguage
import com.example.data.model.OrderType
import com.example.ui.components.DishArtwork
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprIncludedGreen
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprSurfaceElevated

@Composable
fun CartAndCheckoutScreen(
    language: AppLanguage,
    cartItems: List<CartItemEntity>,
    subtotal: Int,
    orderType: OrderType,
    customerName: String,
    customerPhone: String,
    addressOrCarInfo: String,
    orderNote: String,
    onUpdateQty: (Long, Int) -> Unit,
    onRemoveItem: (Long) -> Unit,
    onClearCart: () -> Unit,
    onSelectOrderType: (OrderType) -> Unit,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressOrCarChange: (String) -> Unit,
    onOrderNoteChange: (String) -> Unit,
    onPlaceOrder: (onError: (String) -> Unit) -> Unit,
    onBrowseMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    var validationError by remember { mutableStateOf<String?>(null) }

    if (cartItems.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = BprSurface,
                border = BorderStroke(1.dp, BprOutline),
                modifier = Modifier.size(92.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.ShoppingCartCheckout,
                        contentDescription = null,
                        tint = BprBriocheGold,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = UiStrings.emptyCartTitle(language),
                style = MaterialTheme.typography.headlineSmall,
                color = BprCreamWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = UiStrings.emptyCartDesc(language),
                style = MaterialTheme.typography.bodyMedium,
                color = BprSoftAsh,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onBrowseMenu,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("empty_cart_browse_btn")
            ) {
                Text(UiStrings.browseMenuBtn(language), style = MaterialTheme.typography.labelLarge)
            }
        }
        return
    }

    val deliveryFee = orderType.fee
    val total = subtotal + deliveryFee

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "cart_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = UiStrings.yourCart(language),
                    style = MaterialTheme.typography.headlineMedium,
                    color = BprCreamWhite
                )
                TextButton(
                    onClick = onClearCart,
                    modifier = Modifier.testTag("clear_cart_btn")
                ) {
                    Text(UiStrings.clearCartBtn(language), color = BprFlameRed)
                }
            }
        }

        // Cart Line Items
        items(cartItems, key = { it.id }) { line ->
            val dish = BprMenuRepository.findById(line.menuItemId)
            val addonNames = line.addonIdsCsv
                .split(",")
                .filter { it.isNotBlank() }
                .mapNotNull { id -> BprMenuRepository.allAddons.find { it.id == id }?.name?.get(language) }
            val variantText = if (dish?.priceDouble != null) {
                if (line.variantKey == "double") UiStrings.doubleSize(language) else UiStrings.singleSize(language)
            } else null

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprOutline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (dish != null) {
                        DishArtwork(
                            visualType = dish.visualType,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(14.dp)),
                            iconSize = 46.dp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Text(
                                text = dish?.name?.get(language) ?: line.menuItemId,
                                style = MaterialTheme.typography.titleSmall,
                                color = BprCreamWhite,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = { onRemoveItem(line.id) },
                                modifier = Modifier.testTag("remove_cart_${line.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteOutline,
                                    contentDescription = "Remove item",
                                    tint = BprSoftAsh,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                        }

                        if (!variantText.isNullOrBlank()) {
                            Text(
                                text = variantText,
                                style = MaterialTheme.typography.labelSmall,
                                color = BprBriocheGold
                            )
                        }
                        if (addonNames.isNotEmpty()) {
                            Text(
                                text = "+ ${addonNames.joinToString(", ")}",
                                style = MaterialTheme.typography.bodySmall,
                                color = BprSoftAsh
                            )
                        }
                        if (line.note.isNotBlank()) {
                            Text(
                                text = "\"${line.note}\"",
                                style = MaterialTheme.typography.bodySmall,
                                color = BprBriocheGold.copy(alpha = 0.9f)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = UiStrings.formatPrice(line.unitPrice * line.quantity, language),
                                style = MaterialTheme.typography.titleSmall,
                                color = BprBriocheGold,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = BprSurfaceElevated,
                                border = BorderStroke(1.dp, BprOutline)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { onUpdateQty(line.id, line.quantity - 1) },
                                        modifier = Modifier.testTag("cart_minus_${line.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Remove,
                                            contentDescription = "Decrease",
                                            tint = BprCreamWhite,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Text(
                                        text = line.quantity.toString(),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = BprCreamWhite,
                                        modifier = Modifier.padding(horizontal = 4.dp)
                                    )
                                    IconButton(
                                        onClick = { onUpdateQty(line.id, line.quantity + 1) },
                                        modifier = Modifier.testTag("cart_plus_${line.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Add,
                                            contentDescription = "Increase",
                                            tint = BprCreamWhite,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Order Method Selector (Delivery / Takeaway / Carhop)
        item(key = "order_type_selector") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = UiStrings.orderTypeTitle(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = BprCreamWhite
                )
                OrderType.entries.forEach { option ->
                    val selected = option == orderType
                    val icon = when (option) {
                        OrderType.DELIVERY -> Icons.Rounded.DeliveryDining
                        OrderType.TAKEAWAY -> Icons.Rounded.ShoppingBag
                        OrderType.CARHOP -> Icons.Rounded.DirectionsCar
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable {
                                validationError = null
                                onSelectOrderType(option)
                            }
                            .testTag("order_type_${option.id}"),
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) BprFlameRed.copy(alpha = 0.14f) else BprSurface,
                        border = BorderStroke(
                            width = if (selected) 1.5.dp else 1.dp,
                            color = if (selected) BprFlameRed else BprOutline
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (selected) BprFlameRed else BprSurfaceElevated),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    tint = BprCreamWhite,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = option.title.get(language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BprCreamWhite
                                )
                                Text(
                                    text = option.subtitle.get(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (selected) BprBriocheGold else BprSoftAsh
                                )
                            }
                        }
                    }
                }
            }
        }

        // Customer Details Form
        item(key = "customer_form") {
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
                        text = UiStrings.customerDetailsTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = BprCreamWhite
                    )

                    val tfColors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = BprSurfaceElevated,
                        unfocusedContainerColor = BprSurfaceElevated,
                        focusedBorderColor = BprFlameRed,
                        unfocusedBorderColor = BprOutline,
                        focusedTextColor = BprCreamWhite,
                        unfocusedTextColor = BprCreamWhite,
                        focusedLabelColor = BprBriocheGold,
                        unfocusedLabelColor = BprSoftAsh
                    )

                    OutlinedTextField(
                        value = customerName,
                        onValueChange = {
                            validationError = null
                            onNameChange(it)
                        },
                        label = { Text(UiStrings.nameLabel(language)) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = tfColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("checkout_name_input")
                    )

                    OutlinedTextField(
                        value = customerPhone,
                        onValueChange = {
                            validationError = null
                            onPhoneChange(it)
                        },
                        label = { Text(UiStrings.phoneLabel(language)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(14.dp),
                        colors = tfColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("checkout_phone_input")
                    )

                    val dynamicLabel = when (orderType) {
                        OrderType.DELIVERY -> UiStrings.addressLabel(language)
                        OrderType.CARHOP -> UiStrings.carInfoLabel(language)
                        OrderType.TAKEAWAY -> UiStrings.pickupNoteLabel(language)
                    }
                    OutlinedTextField(
                        value = addressOrCarInfo,
                        onValueChange = {
                            validationError = null
                            onAddressOrCarChange(it)
                        },
                        label = { Text(dynamicLabel) },
                        maxLines = 2,
                        shape = RoundedCornerShape(14.dp),
                        colors = tfColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("checkout_address_input")
                    )

                    OutlinedTextField(
                        value = orderNote,
                        onValueChange = onOrderNoteChange,
                        label = { Text(UiStrings.extraOrderNoteLabel(language)) },
                        maxLines = 2,
                        shape = RoundedCornerShape(14.dp),
                        colors = tfColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("checkout_note_input")
                    )

                    // Payment badge
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = BprSurfaceElevated,
                        border = BorderStroke(1.dp, BprOutline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Payments,
                                contentDescription = null,
                                tint = BprIncludedGreen,
                                modifier = Modifier.size(20.dp)
                            )
                            Column {
                                Text(
                                    text = UiStrings.paymentMethodLabel(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BprSoftAsh
                                )
                                Text(
                                    text = UiStrings.codValue(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BprCreamWhite,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    if (!validationError.isNullOrBlank()) {
                        Text(
                            text = validationError.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = BprFlameRed,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // Order Summary & Place Order CTA
        item(key = "summary") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprBriocheGold.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SummaryRow(UiStrings.subtotalLabel(language), UiStrings.formatPrice(subtotal, language), BprCreamWhite)
                    SummaryRow(
                        UiStrings.deliveryFeeLabel(language),
                        if (deliveryFee == 0) UiStrings.freeLabel(language) else UiStrings.formatPrice(deliveryFee, language),
                        if (deliveryFee == 0) BprIncludedGreen else BprCreamWhite
                    )
                    HorizontalDivider(color = BprOutline, modifier = Modifier.padding(vertical = 4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = UiStrings.totalLabel(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = BprCreamWhite
                        )
                        Text(
                            text = UiStrings.formatPrice(total, language),
                            style = MaterialTheme.typography.headlineSmall,
                            color = BprBriocheGold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = { onPlaceOrder { msg -> validationError = msg } },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("place_order_btn"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed)
                    ) {
                        Text(
                            text = "${UiStrings.placeOrderBtn(language)} • ${UiStrings.formatPrice(total, language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = BprCreamWhite
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = BprSoftAsh)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, color = valueColor, fontWeight = FontWeight.SemiBold)
    }
}
