package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BprDao {
    @Query("SELECT * FROM cart_items ORDER BY id ASC")
    fun observeCartItems(): Flow<List<CartItemEntity>>

    @Query(
        "SELECT * FROM cart_items WHERE menuItemId = :menuItemId AND variantKey = :variantKey " +
            "AND addonIdsCsv = :addonIdsCsv AND note = :note LIMIT 1"
    )
    suspend fun findMatchingCartItem(
        menuItemId: String,
        variantKey: String,
        addonIdsCsv: String,
        note: String
    ): CartItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCartItem(item: CartItemEntity)

    @Query("UPDATE cart_items SET quantity = :quantity WHERE id = :id")
    suspend fun updateCartQuantity(id: Long, quantity: Int)

    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun deleteCartItem(id: Long)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT * FROM orders ORDER BY createdAtMillis DESC")
    fun observeOrders(): Flow<List<OrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity)

    @Query("UPDATE orders SET statusId = :statusId WHERE orderCode = :orderCode")
    suspend fun updateOrderStatus(orderCode: String, statusId: String)

    @Query("DELETE FROM orders WHERE orderCode = :orderCode")
    suspend fun deleteOrder(orderCode: String)
}
