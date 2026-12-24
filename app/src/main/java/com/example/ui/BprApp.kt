package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.RestaurantMenu
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.menu.BprRestaurantInfo
import com.example.ui.components.LanguageTogglePill
import com.example.ui.screens.CartAndCheckoutScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OrdersScreen
import com.example.ui.screens.RecipeDetailScreen
import com.example.ui.screens.StoreInfoScreen
import com.example.ui.state.BprViewModel
import com.example.ui.state.MainTab
import com.example.ui.strings.UiStrings
import com.example.ui.theme.BprBriocheGold
import com.example.ui.theme.BprCharcoal
import com.example.ui.theme.BprCreamWhite
import com.example.ui.theme.BprFlameRed
import com.example.ui.theme.BprOutline
import com.example.ui.theme.BprSoftAsh
import com.example.ui.theme.BprSurface
import com.example.ui.theme.BprTheme

@Composable
fun BprApp(viewModel: BprViewModel) {
    val language by viewModel.language.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val spicyOnly by viewModel.spicyOnly.collectAsStateWithLifecycle()
    val filteredMenu by viewModel.filteredMenu.collectAsStateWithLifecycle()
    val selectedMenuItem by viewModel.selectedMenuItem.collectAsStateWithLifecycle()
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val cartCount by viewModel.cartCount.collectAsStateWithLifecycle()
    val cartSubtotal by viewModel.cartSubtotal.collectAsStateWithLifecycle()
    val orders by viewModel.orders.collectAsStateWithLifecycle()
    val selectedOrderCode by viewModel.selectedOrderCode.collectAsStateWithLifecycle()
    val orderType by viewModel.checkoutOrderType.collectAsStateWithLifecycle()
    val customerName by viewModel.customerName.collectAsStateWithLifecycle()
    val customerPhone by viewModel.customerPhone.collectAsStateWithLifecycle()
    val addressOrCarInfo by viewModel.addressOrCarInfo.collectAsStateWithLifecycle()
    val orderNote by viewModel.orderNote.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.snackbarMessage.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    BprTheme(language = language) {
        val currentDetailItem = selectedMenuItem
        if (currentDetailItem != null) {
            RecipeDetailScreen(
                item = currentDetailItem,
                language = language,
                onLanguageChange = viewModel::setLanguage,
                onBack = viewModel::closeMenuItem,
                onAddToCart = { variantKey, addonIds, qty, note ->
                    viewModel.addCustomizedToCart(currentDetailItem, variantKey, addonIds, qty, note)
                }
            )
            return@BprTheme
        }

        Scaffold(
            containerColor = BprCharcoal,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                Surface(
                    color = BprCharcoal,
                    tonalElevation = 0.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .background(BprFlameRed, RoundedCornerShape(10.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "BPR",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BprCreamWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column {
                                Text(
                                    text = BprRestaurantInfo.brandName.get(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = BprCreamWhite
                                )
                                Text(
                                    text = BprRestaurantInfo.subtitle.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BprBriocheGold
                                )
                            }
                        }

                        LanguageTogglePill(
                            language = language,
                            onToggle = viewModel::setLanguage
                        )
                    }
                }
            },
            bottomBar = {
                Column {
                    // Floating View Cart Strip shown on Menu tab when cart has items
                    AnimatedVisibility(
                        visible = activeTab == MainTab.MENU && cartCount > 0,
                        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
                    ) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                                .clickable { viewModel.selectTab(MainTab.CART) }
                                .testTag("floating_view_cart_bar"),
                            shape = RoundedCornerShape(16.dp),
                            color = BprFlameRed,
                            shadowElevation = 8.dp,
                            border = BorderStroke(1.dp, BprBriocheGold.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.ShoppingCart,
                                        contentDescription = null,
                                        tint = BprCreamWhite,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = UiStrings.viewCartStrip(cartCount, language),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = BprCreamWhite
                                    )
                                }
                                Text(
                                    text = UiStrings.formatPrice(cartSubtotal, language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = BprBriocheGold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    NavigationBar(
                        containerColor = BprSurface,
                        tonalElevation = 4.dp
                    ) {
                        NavigationBarItem(
                            selected = activeTab == MainTab.MENU,
                            onClick = { viewModel.selectTab(MainTab.MENU) },
                            icon = {
                                Icon(
                                    imageVector = if (activeTab == MainTab.MENU) Icons.Rounded.RestaurantMenu else Icons.Outlined.RestaurantMenu,
                                    contentDescription = UiStrings.tabMenu(language)
                                )
                            },
                            label = { Text(UiStrings.tabMenu(language), maxLines = 1) },
                            colors = navItemColors(),
                            modifier = Modifier.testTag("nav_tab_menu")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.ORDERS,
                            onClick = { viewModel.selectTab(MainTab.ORDERS) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (orders.isNotEmpty()) {
                                            Badge(containerColor = BprBriocheGold, contentColor = BprCharcoal) {
                                                Text(orders.size.toString())
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (activeTab == MainTab.ORDERS) Icons.Rounded.ReceiptLong else Icons.Outlined.ReceiptLong,
                                        contentDescription = UiStrings.tabOrders(language)
                                    )
                                }
                            },
                            label = { Text(UiStrings.tabOrders(language), maxLines = 1) },
                            colors = navItemColors(),
                            modifier = Modifier.testTag("nav_tab_orders")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.CART,
                            onClick = { viewModel.selectTab(MainTab.CART) },
                            icon = {
                                BadgedBox(
                                    badge = {
                                        if (cartCount > 0) {
                                            Badge(containerColor = BprFlameRed, contentColor = BprCreamWhite) {
                                                Text(cartCount.toString())
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (activeTab == MainTab.CART) Icons.Rounded.ShoppingCart else Icons.Outlined.ShoppingCart,
                                        contentDescription = UiStrings.tabCart(language)
                                    )
                                }
                            },
                            label = { Text(UiStrings.tabCart(language), maxLines = 1) },
                            colors = navItemColors(),
                            modifier = Modifier.testTag("nav_tab_cart")
                        )

                        NavigationBarItem(
                            selected = activeTab == MainTab.INFO,
                            onClick = { viewModel.selectTab(MainTab.INFO) },
                            icon = {
                                Icon(
                                    imageVector = if (activeTab == MainTab.INFO) Icons.Rounded.Storefront else Icons.Outlined.Storefront,
                                    contentDescription = UiStrings.tabInfo(language)
                                )
                            },
                            label = { Text(UiStrings.tabInfo(language), maxLines = 1) },
                            colors = navItemColors(),
                            modifier = Modifier.testTag("nav_tab_info")
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (activeTab) {
                    MainTab.MENU -> HomeScreen(
                        language = language,
                        selectedCategory = selectedCategory,
                        searchQuery = searchQuery,
                        spicyOnly = spicyOnly,
                        filteredItems = filteredMenu,
                        onSelectCategory = viewModel::selectCategory,
                        onSearchChange = viewModel::updateSearchQuery,
                        onToggleSpicy = viewModel::toggleSpicyOnly,
                        onClearFilters = viewModel::clearFilters,
                        onOpenDish = viewModel::openMenuItem,
                        onQuickAdd = viewModel::quickAddToCart
                    )
                    MainTab.ORDERS -> OrdersScreen(
                        language = language,
                        orders = orders,
                        selectedOrderCode = selectedOrderCode,
                        onSelectOrder = viewModel::openOrder,
                        onCloseOrderDetail = viewModel::closeOrderDetail,
                        onAdvanceStatus = viewModel::advanceOrderStatus,
                        onReorder = viewModel::reorder,
                        onDeleteOrder = viewModel::deleteOrder,
                        onBrowseMenu = { viewModel.selectTab(MainTab.MENU) }
                    )
                    MainTab.CART -> CartAndCheckoutScreen(
                        language = language,
                        cartItems = cartItems,
                        subtotal = cartSubtotal,
                        orderType = orderType,
                        customerName = customerName,
                        customerPhone = customerPhone,
                        addressOrCarInfo = addressOrCarInfo,
                        orderNote = orderNote,
                        onUpdateQty = viewModel::updateCartQuantity,
                        onRemoveItem = viewModel::removeCartItem,
                        onClearCart = viewModel::clearCart,
                        onSelectOrderType = viewModel::setOrderType,
                        onNameChange = viewModel::updateCustomerName,
                        onPhoneChange = viewModel::updateCustomerPhone,
                        onAddressOrCarChange = viewModel::updateAddressOrCarInfo,
                        onOrderNoteChange = viewModel::updateOrderNote,
                        onPlaceOrder = { onErr ->
                            viewModel.submitOrder(
                                onValidationError = onErr,
                                onPlaced = { }
                            )
                        },
                        onBrowseMenu = { viewModel.selectTab(MainTab.MENU) }
                    )
                    MainTab.INFO -> StoreInfoScreen(language = language)
                }
            }
        }
    }
}

@Composable
private fun navItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = BprCreamWhite,
    selectedTextColor = BprBriocheGold,
    indicatorColor = BprFlameRed,
    unselectedIconColor = BprSoftAsh,
    unselectedTextColor = BprSoftAsh
)
