package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.TastiqViewModel
import com.example.ui.screens.CartScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MenuScreen
import com.example.ui.screens.PartyOrdersScreen
import com.example.ui.theme.CreamText
import com.example.ui.theme.DeepMaroon
import com.example.ui.theme.DeepMaroonDark
import com.example.ui.theme.EspressoText
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldLight
import com.example.ui.theme.SoftGoldText
import com.example.ui.theme.TastiqTheme

object TastiqRoutes {
    const val HOME = "home"
    const val MENU = "menu"
    const val PARTY_ORDERS = "party_orders"
    const val CART = "cart"
}

private data class BottomNavTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomNavTabs = listOf(
    BottomNavTab(
        route = TastiqRoutes.HOME,
        label = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    BottomNavTab(
        route = TastiqRoutes.MENU,
        label = "Menu",
        selectedIcon = Icons.Filled.RestaurantMenu,
        unselectedIcon = Icons.Outlined.RestaurantMenu
    ),
    BottomNavTab(
        route = TastiqRoutes.PARTY_ORDERS,
        label = "Party Orders",
        selectedIcon = Icons.Filled.Celebration,
        unselectedIcon = Icons.Outlined.Celebration
    ),
    BottomNavTab(
        route = TastiqRoutes.CART,
        label = "Cart",
        selectedIcon = Icons.Filled.ShoppingCart,
        unselectedIcon = Icons.Outlined.ShoppingCart
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            TastiqTheme {
                TastiqApp()
            }
        }
    }
}

@Composable
fun TastiqApp(
    viewModel: TastiqViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DeepMaroon,
        contentWindowInsets = WindowInsets.safeDrawing,
        bottomBar = {
            Column {
                HorizontalDivider(color = RoyalGold.copy(alpha = 0.3f), thickness = 1.dp)
                NavigationBar(
                    containerColor = DeepMaroonDark,
                    contentColor = CreamText
                ) {
                    bottomNavTabs.forEach { tab ->
                        val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navigateToTab(tab.route) },
                            modifier = Modifier.testTag("nav_${tab.route}"),
                            icon = {
                                if (tab.route == TastiqRoutes.CART && uiState.totalCartCount > 0) {
                                    BadgedBox(
                                        badge = {
                                            Badge(
                                                containerColor = RoyalGold,
                                                contentColor = EspressoText
                                            ) {
                                                Text(
                                                    text = uiState.totalCartCount.toString(),
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    }
                                } else {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                }
                            },
                            label = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = EspressoText,
                                selectedTextColor = RoyalGold,
                                indicatorColor = RoyalGold,
                                unselectedIconColor = SoftGoldText,
                                unselectedTextColor = SoftGoldText
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = TastiqRoutes.HOME,
                modifier = Modifier.fillMaxSize()
            ) {
                composable(TastiqRoutes.HOME) {
                    HomeScreen(
                        uiState = uiState,
                        searchResults = viewModel.filteredHomeSearchResults(),
                        getSelectedVariant = viewModel::getSelectedVariant,
                        getQuantityInCart = viewModel::getQuantityInCart,
                        onSearchQueryChange = viewModel::onHomeSearchChanged,
                        onCategoryClick = { category ->
                            viewModel.selectCategory(category)
                            navigateToTab(TastiqRoutes.MENU)
                        },
                        onSeeFullMenuClick = {
                            viewModel.selectCategory(null)
                            navigateToTab(TastiqRoutes.MENU)
                        },
                        onPartyOrdersClick = { navigateToTab(TastiqRoutes.PARTY_ORDERS) },
                        onSelectVariant = { item, variant -> viewModel.selectVariant(item.id, variant.id) },
                        onAddToCart = viewModel::addToCart,
                        onIncrement = viewModel::addToCart,
                        onDecrement = viewModel::decrementFromCart
                    )
                }

                composable(TastiqRoutes.MENU) {
                    MenuScreen(
                        uiState = uiState,
                        filteredItems = viewModel.filteredMenuItems(),
                        getSelectedVariant = viewModel::getSelectedVariant,
                        getQuantityInCart = viewModel::getQuantityInCart,
                        onSearchQueryChange = viewModel::onMenuSearchChanged,
                        onSelectCategory = viewModel::selectCategory,
                        onSelectDietaryFilter = viewModel::selectDietaryFilter,
                        onSelectVariant = { item, variant -> viewModel.selectVariant(item.id, variant.id) },
                        onAddToCart = viewModel::addToCart,
                        onIncrement = viewModel::addToCart,
                        onDecrement = viewModel::decrementFromCart,
                        onBackToHome = { navigateToTab(TastiqRoutes.HOME) }
                    )
                }

                composable(TastiqRoutes.PARTY_ORDERS) {
                    PartyOrdersScreen(
                        uiState = uiState,
                        onSelectOccasion = viewModel::selectPartyOccasion,
                        onNameChange = viewModel::onPartyNameChanged,
                        onPhoneChange = viewModel::onPartyPhoneChanged,
                        onDateSelected = viewModel::onPartyDateSelected,
                        onSelectPersons = viewModel::selectPartyPersons,
                        onUpdatePackQuantity = viewModel::updatePartyPackQuantity,
                        onNotesChange = viewModel::onPartyNotesChanged,
                        onValidateAndBuildMessage = viewModel::validateAndBuildPartyWhatsAppMessage,
                        onBackToHome = { navigateToTab(TastiqRoutes.HOME) }
                    )
                }

                composable(TastiqRoutes.CART) {
                    CartScreen(
                        uiState = uiState,
                        onUpdateQuantity = viewModel::updateCartItemQuantity,
                        onClearCart = viewModel::clearCart,
                        onAddressChange = viewModel::onDeliveryAddressChanged,
                        onPhoneChange = viewModel::onCustomerPhoneChanged,
                        onProceedToPay = { viewModel.proceedToPay() },
                        onDismissPaymentSheet = viewModel::dismissPaymentSheet,
                        buildWhatsAppMessage = viewModel::buildCartWhatsAppMessage,
                        onBrowseMenuClick = {
                            viewModel.selectCategory(null)
                            navigateToTab(TastiqRoutes.MENU)
                        },
                        onBackToHome = { navigateToTab(TastiqRoutes.HOME) }
                    )
                }
            }

            // Floating Swiggy-style View Cart Bar on Home & Menu
            val showFloatingCart = uiState.totalCartCount > 0 &&
                (currentRoute == TastiqRoutes.HOME || currentRoute == TastiqRoutes.MENU)

            AnimatedVisibility(
                visible = showFloatingCart,
                enter = slideInVertically(initialOffsetY = { it }),
                exit = slideOutVertically(targetOffsetY = { it }),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navigateToTab(TastiqRoutes.CART) }
                        .testTag("floating_view_cart_bar"),
                    color = RoyalGold,
                    shape = RoundedCornerShape(16.dp),
                    shadowElevation = 8.dp,
                    border = BorderStroke(1.dp, RoyalGoldLight)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 13.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ShoppingBag,
                                contentDescription = null,
                                tint = EspressoText,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "${uiState.totalCartCount} item${if (uiState.totalCartCount > 1) "s" else ""} • ₹${uiState.cartSubtotal}",
                                style = MaterialTheme.typography.titleSmall,
                                color = EspressoText,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "View Cart",
                                style = MaterialTheme.typography.labelLarge,
                                color = EspressoText,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Go to Cart",
                                tint = EspressoText,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
