package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.BprOrderRepository
import com.example.data.local.CartItemEntity
import com.example.data.local.OrderEntity
import com.example.data.menu.BprMenuRepository
import com.example.data.model.AppLanguage
import com.example.data.model.MenuCategory
import com.example.data.model.MenuItem
import com.example.data.model.OrderStatus
import com.example.data.model.OrderType
import com.example.ui.strings.UiStrings
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab {
    MENU, ORDERS, CART, INFO
}

data class MenuFilterState(
    val language: AppLanguage,
    val selectedCategory: MenuCategory = MenuCategory.ALL,
    val searchQuery: String = "",
    val spicyOnly: Boolean = false
)

class BprViewModel(
    private val repository: BprOrderRepository
) : ViewModel() {

    private val _language = MutableStateFlow(repository.getSavedLanguage())
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _activeTab = MutableStateFlow(MainTab.MENU)
    val activeTab: StateFlow<MainTab> = _activeTab.asStateFlow()

    private val _selectedCategory = MutableStateFlow(MenuCategory.ALL)
    val selectedCategory: StateFlow<MenuCategory> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _spicyOnly = MutableStateFlow(false)
    val spicyOnly: StateFlow<Boolean> = _spicyOnly.asStateFlow()

    private val _selectedMenuItemId = MutableStateFlow<String?>(null)
    val selectedMenuItem: StateFlow<MenuItem?> = _selectedMenuItemId
        .combine(_language) { id, _ -> id?.let { BprMenuRepository.findById(it) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    private val _selectedOrderCode = MutableStateFlow<String?>(null)
    val selectedOrderCode: StateFlow<String?> = _selectedOrderCode.asStateFlow()

    private val _checkoutOrderType = MutableStateFlow(OrderType.DELIVERY)
    val checkoutOrderType: StateFlow<OrderType> = _checkoutOrderType.asStateFlow()

    private val _customerName = MutableStateFlow(repository.getSavedCustomerName())
    val customerName: StateFlow<String> = _customerName.asStateFlow()

    private val _customerPhone = MutableStateFlow(repository.getSavedCustomerPhone())
    val customerPhone: StateFlow<String> = _customerPhone.asStateFlow()

    private val _addressOrCarInfo = MutableStateFlow(repository.getSavedCustomerAddress())
    val addressOrCarInfo: StateFlow<String> = _addressOrCarInfo.asStateFlow()

    private val _orderNote = MutableStateFlow("")
    val orderNote: StateFlow<String> = _orderNote.asStateFlow()

    private val _snackbarMessage = MutableSharedFlow<String>()
    val snackbarMessage = _snackbarMessage.asSharedFlow()

    val cartItems: StateFlow<List<CartItemEntity>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders: StateFlow<List<OrderEntity>> = repository.orders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredMenu: StateFlow<List<MenuItem>> = combine(
        _selectedCategory,
        _searchQuery,
        _language,
        _spicyOnly
    ) { category, query, lang, spicy ->
        BprMenuRepository.filterItems(category, query, lang, spicy)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BprMenuRepository.allItems)

    val cartCount: StateFlow<Int> = cartItems
        .combine(_language) { items, _ -> items.sumOf { it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val cartSubtotal: StateFlow<Int> = cartItems
        .combine(_language) { items, _ -> items.sumOf { it.unitPrice * it.quantity } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun setLanguage(lang: AppLanguage) {
        _language.value = lang
        repository.saveLanguage(lang)
    }

    fun selectTab(tab: MainTab) {
        _activeTab.value = tab
        if (tab != MainTab.MENU) {
            _selectedMenuItemId.value = null
        }
        if (tab != MainTab.ORDERS) {
            _selectedOrderCode.value = null
        }
    }

    fun selectCategory(category: MenuCategory) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleSpicyOnly() {
        _spicyOnly.value = !_spicyOnly.value
    }

    fun clearFilters() {
        _selectedCategory.value = MenuCategory.ALL
        _searchQuery.value = ""
        _spicyOnly.value = false
    }

    fun openMenuItem(item: MenuItem) {
        _selectedMenuItemId.value = item.id
    }

    fun closeMenuItem() {
        _selectedMenuItemId.value = null
    }

    fun openOrder(orderCode: String) {
        _selectedOrderCode.value = orderCode
    }

    fun closeOrderDetail() {
        _selectedOrderCode.value = null
    }

    fun quickAddToCart(item: MenuItem) {
        viewModelScope.launch {
            repository.addToCart(
                menuItemId = item.id,
                variantKey = "single",
                addonIds = emptyList(),
                quantity = 1,
                note = ""
            )
            _snackbarMessage.emit("${item.name.get(_language.value)} — ${UiStrings.addedToCart(_language.value)}")
        }
    }

    fun addCustomizedToCart(
        item: MenuItem,
        variantKey: String,
        addonIds: List<String>,
        quantity: Int,
        note: String
    ) {
        viewModelScope.launch {
            repository.addToCart(
                menuItemId = item.id,
                variantKey = variantKey,
                addonIds = addonIds,
                quantity = quantity,
                note = note
            )
            _snackbarMessage.emit("${item.name.get(_language.value)} — ${UiStrings.addedToCart(_language.value)}")
            _selectedMenuItemId.value = null
        }
    }

    fun updateCartQuantity(id: Long, newQuantity: Int) {
        viewModelScope.launch { repository.updateQuantity(id, newQuantity) }
    }

    fun removeCartItem(id: Long) {
        viewModelScope.launch { repository.removeCartItem(id) }
    }

    fun clearCart() {
        viewModelScope.launch { repository.clearCart() }
    }

    fun setOrderType(type: OrderType) {
        _checkoutOrderType.value = type
    }

    fun updateCustomerName(value: String) {
        _customerName.value = value
    }

    fun updateCustomerPhone(value: String) {
        _customerPhone.value = value
    }

    fun updateAddressOrCarInfo(value: String) {
        _addressOrCarInfo.value = value
    }

    fun updateOrderNote(value: String) {
        _orderNote.value = value
    }

    fun submitOrder(onValidationError: (String) -> Unit, onPlaced: (OrderEntity) -> Unit) {
        val lang = _language.value
        val name = _customerName.value.trim()
        val phone = _customerPhone.value.trim()
        val info = _addressOrCarInfo.value.trim()
        val type = _checkoutOrderType.value
        val currentCart = cartItems.value

        if (currentCart.isEmpty()) return
        if (name.isEmpty()) {
            onValidationError(UiStrings.validationName(lang))
            return
        }
        if (phone.filter { it.isDigit() }.length < 10) {
            onValidationError(UiStrings.validationPhone(lang))
            return
        }
        if (type == OrderType.DELIVERY && info.isEmpty()) {
            onValidationError(UiStrings.validationAddress(lang))
            return
        }
        if (type == OrderType.CARHOP && info.isEmpty()) {
            onValidationError(UiStrings.validationCar(lang))
            return
        }

        viewModelScope.launch {
            val placed = repository.placeOrder(
                currentCart = currentCart,
                orderType = type,
                customerName = name,
                customerPhone = phone,
                addressOrCarInfo = info,
                specialNotes = _orderNote.value
            )
            _orderNote.value = ""
            _selectedOrderCode.value = placed.orderCode
            _activeTab.value = MainTab.ORDERS
            _snackbarMessage.emit(UiStrings.orderSuccessBanner(lang))
            onPlaced(placed)
        }
    }

    fun advanceOrderStatus(order: OrderEntity) {
        val current = OrderStatus.fromId(order.statusId)
        val next = when (current) {
            OrderStatus.RECEIVED -> OrderStatus.PREPARING
            OrderStatus.PREPARING -> OrderStatus.READY
            OrderStatus.READY -> OrderStatus.COMPLETED
            OrderStatus.COMPLETED -> OrderStatus.COMPLETED
        }
        if (next != current) {
            viewModelScope.launch { repository.updateOrderStatus(order.orderCode, next) }
        }
    }

    fun reorder(order: OrderEntity) {
        viewModelScope.launch {
            repository.reorder(order)
            _selectedOrderCode.value = null
            _activeTab.value = MainTab.CART
            _snackbarMessage.emit(UiStrings.addedToCart(_language.value))
        }
    }

    fun deleteOrder(orderCode: String) {
        viewModelScope.launch {
            repository.deleteOrder(orderCode)
            if (_selectedOrderCode.value == orderCode) {
                _selectedOrderCode.value = null
            }
        }
    }
}

class BprViewModelFactory(
    private val repository: BprOrderRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BprViewModel::class.java)) {
            return BprViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
