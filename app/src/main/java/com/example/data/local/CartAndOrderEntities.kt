package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val menuItemId: String,
    val variantKey: String, // "single" or "double"
    val unitPrice: Int,     // base + addons price per 1 qty
    val addonIdsCsv: String,
    val quantity: Int,
    val note: String
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey val orderCode: String, // e.g., "BPR-4821"
    val createdAtMillis: Long,
    val orderTypeId: String,           // "delivery" | "takeaway" | "carhop"
    val statusId: String,              // "received" | "preparing" | "ready" | "completed"
    val customerName: String,
    val customerPhone: String,
    val addressOrCarInfo: String,
    val specialNotes: String,
    val subtotal: Int,
    val deliveryFee: Int,
    val totalAmount: Int,
    val itemsSummaryJson: String       // Simple pipe/newline serialized snapshot for offline resilience
)

data class OrderLineSnapshot(
    val menuItemId: String,
    val variantKey: String,
    val addonIds: List<String>,
    val quantity: Int,
    val unitPrice: Int,
    val note: String
) {
    fun encode(): String {
        val safeNote = note.replace("||", " ").replace(";;", " ").replace("::", " ")
        val addons = addonIds.joinToString(",")
        return listOf(menuItemId, variantKey, addons, quantity.toString(), unitPrice.toString(), safeNote)
            .joinToString("::")
    }

    companion object {
        fun decodeAll(encoded: String): List<OrderLineSnapshot> {
            if (encoded.isBlank()) return emptyList()
            return encoded.split(";;").mapNotNull { chunk ->
                val parts = chunk.split("::")
                if (parts.size < 5) return@mapNotNull null
                val addonList = parts[2].split(",").filter { it.isNotBlank() }
                OrderLineSnapshot(
                    menuItemId = parts[0],
                    variantKey = parts[1],
                    addonIds = addonList,
                    quantity = parts[3].toIntOrNull() ?: 1,
                    unitPrice = parts[4].toIntOrNull() ?: 0,
                    note = parts.getOrNull(5).orEmpty()
                )
            }
        }

        fun encodeAll(items: List<OrderLineSnapshot>): String =
            items.joinToString(";;") { it.encode() }
    }
}
