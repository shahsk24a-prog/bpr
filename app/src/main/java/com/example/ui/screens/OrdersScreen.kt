package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.OrderEntity
import com.example.data.local.OrderLineSnapshot
import com.example.data.menu.BprMenuRepository
import com.example.data.model.AppLanguage
import com.example.data.model.OrderStatus
import com.example.data.model.OrderType
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCharcoal
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprIncludedGreen
import com.example.ui.theme.BprIncludedGreenBg
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprSurfaceElevated
import com.example.ui.theme.BprWhatsAppGreen
import com.example.ui.util.BprActions
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrdersScreen(
    language: AppLanguage,
    orders: List<OrderEntity>,
    selectedOrderCode: String?,
    onSelectOrder: (String) -> Unit,
    onCloseOrderDetail: () -> Unit,
    onAdvanceStatus: (OrderEntity) -> Unit,
    onReorder: (OrderEntity) -> Unit,
    onDeleteOrder: (String) -> Unit,
    onBrowseMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedOrder = orders.find { it.orderCode == selectedOrderCode }
    if (selectedOrder != null) {
        OrderReceiptDetailView(
            order = selectedOrder,
            language = language,
            onBack = onCloseOrderDetail,
            onAdvanceStatus = { onAdvanceStatus(selectedOrder) },
            onReorder = { onReorder(selectedOrder) },
            onDelete = { onDeleteOrder(selectedOrder.orderCode) },
            modifier = modifier
        )
        return
    }

    if (orders.isEmpty()) {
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
                        imageVector = Icons.Rounded.ReceiptLong,
                        contentDescription = null,
                        tint = BprBriocheGold,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = UiStrings.emptyOrdersTitle(language),
                style = MaterialTheme.typography.headlineSmall,
                color = BprCreamWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = UiStrings.emptyOrdersDesc(language),
                style = MaterialTheme.typography.bodyMedium,
                color = BprSoftAsh,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onBrowseMenu,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BprFlameRed),
                modifier = Modifier.height(48.dp)
            ) {
                Text(UiStrings.browseMenuBtn(language), style = MaterialTheme.typography.labelLarge)
            }
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "orders_header") {
            Text(
                text = UiStrings.ordersTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = BprCreamWhite
            )
        }

        items(orders, key = { it.orderCode }) { order ->
            val status = OrderStatus.fromId(order.statusId)
            val orderType = OrderType.fromId(order.orderTypeId)
            val itemCount = OrderLineSnapshot.decodeAll(order.itemsSummaryJson).sumOf { it.quantity }
            val dateText = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
                .format(Date(order.createdAtMillis))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectOrder(order.orderCode) }
                    .testTag("order_card_${order.orderCode}"),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(
                    1.dp,
                    if (status == OrderStatus.COMPLETED) BprIncludedGreen.copy(alpha = 0.45f) else BprOutline
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = order.orderCode,
                            style = MaterialTheme.typography.titleMedium,
                            color = BprCreamWhite,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(50.dp),
                            color = if (status == OrderStatus.COMPLETED) BprIncludedGreenBg else BprFlameRed.copy(alpha = 0.18f)
                        ) {
                            Text(
                                text = status.label.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (status == OrderStatus.COMPLETED) BprIncludedGreen else BprBriocheGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = "${orderType.title.get(language)} • $itemCount ${UiStrings.allDishes(language)} • $dateText",
                        style = MaterialTheme.typography.bodySmall,
                        color = BprSoftAsh
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = UiStrings.formatPrice(order.totalAmount, language),
                            style = MaterialTheme.typography.titleSmall,
                            color = BprBriocheGold,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = UiStrings.orderReceiptBtn(language),
                            style = MaterialTheme.typography.labelLarge,
                            color = BprFlameRed
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun OrderReceiptDetailView(
    order: OrderEntity,
    language: AppLanguage,
    onBack: () -> Unit,
    onAdvanceStatus: () -> Unit,
    onReorder: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val status = OrderStatus.fromId(order.statusId)
    val orderType = OrderType.fromId(order.orderTypeId)
    val lines = OrderLineSnapshot.decodeAll(order.itemsSummaryJson)
    val dateText = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        .format(Date(order.createdAtMillis))

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "receipt_topbar") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("order_detail_back")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = UiStrings.backDesc(language),
                            tint = BprCreamWhite
                        )
                    }
                    Text(
                        text = order.orderCode,
                        style = MaterialTheme.typography.headlineSmall,
                        color = BprCreamWhite
                    )
                }
                IconButton(onClick = onDelete, modifier = Modifier.testTag("order_delete_btn")) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = UiStrings.deleteOrderBtn(language),
                        tint = BprSoftAsh
                    )
                }
            }
        }

        // Status Tracker Card
        item(key = "status_card") {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BprSurface),
                border = BorderStroke(1.dp, BprBriocheGold.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = status.label.get(language),
                        style = MaterialTheme.typography.headlineSmall,
                        color = if (status == OrderStatus.COMPLETED) BprIncludedGreen else BprBriocheGold
                    )
                    Text(
                        text = status.description.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = BprSoftAsh
                    )

                    // 4-step visual progress bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OrderStatus.entries.forEach { step ->
                            val reached = step.stepIndex <= status.stepIndex
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(50.dp))
                                        .background(if (reached) BprIncludedGreen else BprSurfaceElevated)
                                )
                                Text(
                                    text = step.label.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (reached) BprCreamWhite else BprSoftAsh,
                                    maxLines = 1,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Primary real dispatch actions: WhatsApp + Call BPR
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                val msg = BprActions.formatOrderReceiptMessage(order, language)
                                BprActions.openWhatsAppOrder(context, msg)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("send_whatsapp_btn"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BprWhatsAppGreen)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Chat,
                                contentDescription = null,
                                tint = BprCharcoal,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = UiStrings.sendWhatsAppBtn(language),
                                color = BprCharcoal,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }

                        OutlinedButton(
                            onClick = { BprActions.dialRestaurant(context) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("call_bpr_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, BprBriocheGold)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Call,
                                contentDescription = null,
                                tint = BprBriocheGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = UiStrings.callBprBtn(language),
                                color = BprBriocheGold,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }

                    if (status != OrderStatus.COMPLETED) {
                        TextButton(
                            onClick = onAdvanceStatus,
                            modifier = Modifier
                                .align(Alignment.End)
                                .testTag("advance_status_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = BprIncludedGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = UiStrings.advanceStatusBtn(language),
                                color = BprIncludedGreen
                            )
                        }
                    }
                }
            }
        }

        // Order Items Receipt Card
        item(key = "receipt_items") {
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
                        text = UiStrings.orderSummaryTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = BprCreamWhite
                    )
                    Text(
                        text = "${orderType.title.get(language)} • $dateText",
                        style = MaterialTheme.typography.bodySmall,
                        color = BprSoftAsh
                    )
                    Text(
                        text = "${order.customerName} (${order.customerPhone})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = BprCreamWhite
                    )
                    if (order.addressOrCarInfo.isNotBlank()) {
                        Text(
                            text = order.addressOrCarInfo,
                            style = MaterialTheme.typography.bodySmall,
                            color = BprBriocheGold
                        )
                    }
                    if (order.specialNotes.isNotBlank()) {
                        Text(
                            text = "\"${order.specialNotes}\"",
                            style = MaterialTheme.typography.bodySmall,
                            color = BprSoftAsh
                        )
                    }

                    HorizontalDivider(color = BprOutline, modifier = Modifier.padding(vertical = 4.dp))

                    lines.forEach { snap ->
                        val dish = BprMenuRepository.findById(snap.menuItemId)
                        val name = dish?.name?.get(language) ?: snap.menuItemId
                        val variant = if (dish?.priceDouble != null) {
                            if (snap.variantKey == "double") " (${UiStrings.doubleSize(language)})"
                            else " (${UiStrings.singleSize(language)})"
                        } else ""
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${snap.quantity}x $name$variant",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BprCreamWhite
                                )
                                if (snap.addonIds.isNotEmpty()) {
                                    val addonsText = snap.addonIds.mapNotNull { id ->
                                        BprMenuRepository.allAddons.find { it.id == id }?.name?.get(language)
                                    }.joinToString(", ")
                                    Text(
                                        text = "+ $addonsText",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = BprSoftAsh
                                    )
                                }
                            }
                            Text(
                                text = UiStrings.formatPrice(snap.unitPrice * snap.quantity, language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = BprBriocheGold,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    HorizontalDivider(color = BprOutline, modifier = Modifier.padding(vertical = 4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(UiStrings.subtotalLabel(language), color = BprSoftAsh, style = MaterialTheme.typography.bodyMedium)
                        Text(UiStrings.formatPrice(order.subtotal, language), color = BprCreamWhite, style = MaterialTheme.typography.bodyMedium)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(UiStrings.deliveryFeeLabel(language), color = BprSoftAsh, style = MaterialTheme.typography.bodyMedium)
                        Text(
                            if (order.deliveryFee == 0) UiStrings.freeLabel(language) else UiStrings.formatPrice(order.deliveryFee, language),
                            color = if (order.deliveryFee == 0) BprIncludedGreen else BprCreamWhite,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(UiStrings.totalLabel(language), color = BprCreamWhite, style = MaterialTheme.typography.titleMedium)
                        Text(UiStrings.formatPrice(order.totalAmount, language), color = BprBriocheGold, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }

        // Reorder button
        item(key = "reorder_btn") {
            OutlinedButton(
                onClick = onReorder,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("reorder_btn"),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BprFlameRed)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Replay,
                    contentDescription = null,
                    tint = BprFlameRed,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(UiStrings.reorderBtn(language), color = BprFlameRed, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
