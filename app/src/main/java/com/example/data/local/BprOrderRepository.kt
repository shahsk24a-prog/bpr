package com.example.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.data.menu.BprMenuRepository
import com.example.data.model.AppLanguage
import com.example.data.model.OrderStatus
import com.example.data.model.OrderType
import kotlinx.coroutines.flow.Flow
import kotlin.random.Random

class BprOrderRepository(
    private val dao: BprDao,
    context: Context
) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("bpr_prefs", Context.MODE_PRIVATE)

    val cartItems: Flow<List<CartItemEntity>> = dao.observeCartItems()
    val orders: Flow<List<OrderEntity>> = dao.observeOrders()

    fun getSavedLanguage(): AppLanguage {
        val code = prefs.getString(KEY_LANGUAGE, AppLanguage.ENGLISH.code)
        return if (code == AppLanguage.URDU.code) AppLanguage.URDU else AppLanguage.ENGLISH
    }

    fun saveLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.code).apply()
    }

    fun getSavedCustomerName(): String = prefs.getString(KEY_CUST_NAME, "").orEmpty()
    fun getSavedCustomerPhone(): String = prefs.getString(KEY_CUST_PHONE, "").orEmpty()
    fun getSavedCustomerAddress(): String = prefs.getString(KEY_CUST_ADDRESS, "").orEmpty()

    private fun saveCustomerDefaults(name: String, phone: String, address: String, isDelivery: Boolean) {
        prefs.edit().apply {
            putString(KEY_CUST_NAME, name.trim())
            putString(KEY_CUST_PHONE, phone.trim())
            if (isDelivery && address.isNotBlank()) {
                putString(KEY_CUST_ADDRESS, address.trim())
            }
            apply()
        }
    }

    suspend fun addToCart(
        menuItemId: String,
        variantKey: String,
        addonIds: List<String>,
        quantity: Int,
        note: String
    ) {
        val item = BprMenuRepository.findById(menuItemId) ?: return
        val basePrice = if (variantKey == "double" && item.priceDouble != null) {
            item.priceDouble
        } else {
            item.priceSingle
        }
        val sortedAddonIds = addonIds.distinct().sorted()
        val addonsCost = sortedAddonIds.sumOf { addonId ->
            BprMenuRepository.allAddons.find { it.id == addonId }?.price ?: 0
        }
        val unitPrice = basePrice + addonsCost
        val csv = sortedAddonIds.joinToString(",")
        val trimmedNote = note.trim()

        val existing = dao.findMatchingCartItem(menuItemId, variantKey, csv, trimmedNote)
        if (existing != null) {
            dao.updateCartQuantity(existing.id, existing.quantity + quantity.coerceAtLeast(1))
        } else {
            dao.upsertCartItem(
                CartItemEntity(
                    menuItemId = menuItemId,
                    variantKey = variantKey,
                    unitPrice = unitPrice,
                    addonIdsCsv = csv,
                    quantity = quantity.coerceAtLeast(1),
                    note = trimmedNote
                )
            )
        }
    }

    suspend fun updateQuantity(cartItemId: Long, newQuantity: Int) {
        if (newQuantity <= 0) {
            dao.deleteCartItem(cartItemId)
        } else {
            dao.updateCartQuantity(cartItemId, newQuantity.coerceAtMost(99))
        }
    }

    suspend fun removeCartItem(cartItemId: Long) {
        dao.deleteCartItem(cartItemId)
    }

    suspend fun clearCart() {
        dao.clearCart()
    }

    suspend fun placeOrder(
        currentCart: List<CartItemEntity>,
        orderType: OrderType,
        customerName: String,
        customerPhone: String,
        addressOrCarInfo: String,
        specialNotes: String
    ): OrderEntity {
        val subtotal = currentCart.sumOf { it.unitPrice * it.quantity }
        val fee = orderType.fee
        val total = subtotal + fee
        val orderCode = "BPR-${Random.nextInt(1000, 9999)}"
        val snapshots = currentCart.map {
            OrderLineSnapshot(
                menuItemId = it.menuItemId,
                variantKey = it.variantKey,
                addonIds = it.addonIdsCsv.split(",").filter { id -> id.isNotBlank() },
                quantity = it.quantity,
                unitPrice = it.unitPrice,
                note = it.note
            )
        }
        val order = OrderEntity(
            orderCode = orderCode,
            createdAtMillis = System.currentTimeMillis(),
            orderTypeId = orderType.id,
            statusId = OrderStatus.RECEIVED.id,
            customerName = customerName.trim(),
            customerPhone = customerPhone.trim(),
            addressOrCarInfo = addressOrCarInfo.trim(),
            specialNotes = specialNotes.trim(),
            subtotal = subtotal,
            deliveryFee = fee,
            totalAmount = total,
            itemsSummaryJson = OrderLineSnapshot.encodeAll(snapshots)
        )
        dao.insertOrder(order)
        dao.clearCart()
        saveCustomerDefaults(customerName, customerPhone, addressOrCarInfo, orderType == OrderType.DELIVERY)
        return order
    }

    suspend fun updateOrderStatus(orderCode: String, status: OrderStatus) {
        dao.updateOrderStatus(orderCode, status.id)
    }

    suspend fun reorder(order: OrderEntity) {
        val snapshots = OrderLineSnapshot.decodeAll(order.itemsSummaryJson)
        snapshots.forEach { snap ->
            addToCart(
                menuItemId = snap.menuItemId,
                variantKey = snap.variantKey,
                addonIds = snap.addonIds,
                quantity = snap.quantity,
                note = snap.note
            )
        }
    }

    suspend fun deleteOrder(orderCode: String) {
        dao.deleteOrder(orderCode)
    }

    companion object {
        private const val KEY_LANGUAGE = "app_language"
        private const val KEY_CUST_NAME = "last_customer_name"
        private const val KEY_CUST_PHONE = "last_customer_phone"
        private const val KEY_CUST_ADDRESS = "last_customer_address"
    }
}
