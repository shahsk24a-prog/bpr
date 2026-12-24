package com.example.ui.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.local.OrderEntity
import com.example.data.local.OrderLineSnapshot
import com.example.data.menu.BprMenuRepository
import com.example.data.menu.BprRestaurantInfo
import com.example.data.model.AppLanguage
import com.example.data.model.OrderType
import com.example.ui.strings.UiStrings
import java.net.URLEncoder
import java.util.Calendar

object BprActions {

    fun isRestaurantOpenNow(): Boolean {
        val cal = Calendar.getInstance()
        val day = cal.get(Calendar.DAY_OF_WEEK)
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        // Mon-Thu: 12:00 PM till 3:00 AM | Fri-Sun: 12:00 PM till 4:00 AM
        val isWeekendLate = day == Calendar.FRIDAY || day == Calendar.SATURDAY || day == Calendar.SUNDAY
        val earlyClosingHour = if (isWeekendLate) 4 else 3
        return hour >= 12 || hour < earlyClosingHour
    }

    fun formatOrderReceiptMessage(order: OrderEntity, language: AppLanguage): String {
        val orderType = OrderType.fromId(order.orderTypeId)
        val lines = OrderLineSnapshot.decodeAll(order.itemsSummaryJson)
        val sb = StringBuilder()
        sb.appendLine("🍔 *BPR — ${BprRestaurantInfo.tagline.get(language)}*")
        sb.appendLine("Order ID: *${order.orderCode}*")
        sb.appendLine("Type: ${orderType.title.get(language)}")
        sb.appendLine("Name: ${order.customerName}")
        sb.appendLine("Phone: ${order.customerPhone}")
        if (order.addressOrCarInfo.isNotBlank()) {
            val label = when (orderType) {
                OrderType.DELIVERY -> if (language.isUrdu) "پتہ" else "Address"
                OrderType.CARHOP -> if (language.isUrdu) "گاڑی" else "Car"
                OrderType.TAKEAWAY -> if (language.isUrdu) "پک اپ وقت" else "Pickup"
            }
            sb.appendLine("$label: ${order.addressOrCarInfo}")
        }
        sb.appendLine("----------------")
        lines.forEach { snap ->
            val item = BprMenuRepository.findById(snap.menuItemId)
            val name = item?.name?.get(language) ?: snap.menuItemId
            val variant = if (item?.priceDouble != null) {
                if (snap.variantKey == "double") {
                    if (language.isUrdu) " (ڈبل)" else " (Double)"
                } else {
                    if (language.isUrdu) " (سنگل)" else " (Single)"
                }
            } else ""
            sb.appendLine("${snap.quantity}x $name$variant — Rs. ${snap.unitPrice * snap.quantity}")
            if (snap.addonIds.isNotEmpty()) {
                val addonNames = snap.addonIds.mapNotNull { id ->
                    BprMenuRepository.allAddons.find { it.id == id }?.name?.get(language)
                }.joinToString(", ")
                if (addonNames.isNotBlank()) sb.appendLine("   + $addonNames")
            }
            if (snap.note.isNotBlank()) sb.appendLine("   Note: ${snap.note}")
        }
        sb.appendLine("----------------")
        sb.appendLine("Subtotal: Rs. ${order.subtotal}")
        sb.appendLine("Delivery: ${if (order.deliveryFee == 0) "FREE" else "Rs. ${order.deliveryFee}"}")
        sb.appendLine("*Total: Rs. ${order.totalAmount}*")
        if (order.specialNotes.isNotBlank()) {
            sb.appendLine("Order Note: ${order.specialNotes}")
        }
        return sb.toString()
    }

    fun openWhatsAppOrder(context: Context, message: String) {
        val encoded = URLEncoder.encode(message, "UTF-8")
        val uri = Uri.parse("https://wa.me/${BprRestaurantInfo.WHATSAPP_NUMBER}?text=$encoded")
        val intent = Intent(Intent.ACTION_VIEW, uri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching {
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "WhatsApp not available — calling or copying order.", Toast.LENGTH_SHORT).show()
            copyToClipboard(context, "BPR Order", message, "Order text copied!")
        }
    }

    fun dialRestaurant(context: Context) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${BprRestaurantInfo.PHONE_RAW}")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }

    fun openMaps(context: Context) {
        val query = Uri.encode(BprRestaurantInfo.MAPS_QUERY)
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching {
            context.startActivity(intent)
        }.onFailure {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com/maps/search/?api=1&query=$query")
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
            runCatching { context.startActivity(webIntent) }
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String, toastMessage: String? = null) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
        if (!toastMessage.isNullOrBlank()) {
            Toast.makeText(context, toastMessage, Toast.LENGTH_SHORT).show()
        }
    }

    fun openAddressFeedback(context: Context, language: AppLanguage) {
        copyToClipboard(
            context = context,
            label = "BPR Address",
            text = BprRestaurantInfo.address.get(language),
            toastMessage = UiStrings.addressCopied(language)
        )
    }
}
