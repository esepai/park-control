package com.kgfriend.park_control

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.ui.tooling.preview.Preview
import com.kgfriend.park_control.data.*
import com.kgfriend.park_control.ui.operator.*
import com.kgfriend.park_control.ui.client.*

@Composable
@Preview
fun OperatorApp(
    stateManager: CashierStateManager,
    onOpenClientScreen: () -> Unit = {},
    onCloseClientScreen: () -> Unit = {}
) {
    val state by stateManager.state
    
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
        ) {
            // Header
            TopAppBar(
                stateManager = stateManager,
                onOpenClientScreen = onOpenClientScreen,
                onCloseClientScreen = onCloseClientScreen
            )
            
            Row(
                modifier = Modifier.fillMaxSize(),

            ) {
                // Left Navigation Panel (8.4% of screen width - 162px at 1920px)
                SkyParkNavigationPanel(
                    selectedCategory = state.selectedCategory,
                    onCategorySelected = { category ->
                        stateManager.updateSelectedCategory(category)
                    },
                    modifier = Modifier.fillMaxWidth(0.084375f).fillMaxHeight()
                )
                
                // Center Content Area (55.6% of screen width - 1068px at 1920px)
                SkyParkContentArea(
                    category = state.selectedCategory,
                    onAddToBasket = { item, quantity, notes ->
                        stateManager.addToBasket(item, quantity, notes)
                    },
                    modifier = Modifier.fillMaxWidth(0.607f).fillMaxHeight() // 55.6% / (100% - 8.4%) = 60.7%
                )
                
                // Right Basket Panel (35.9% of screen width - 690px at 1920px)
                SkyParkBasketPanel(
                    basket = state.basket,
                    total = state.basketTotal,
                    onUpdateQuantity = { itemId, quantity ->
                        stateManager.updateBasketItemQuantity(itemId, quantity)
                    },
                    onRemoveItem = { itemId ->
                        stateManager.removeFromBasket(itemId)
                    },
                    onClearBasket = {
                        stateManager.clearBasket()
                    },
                    onInitiatePayment = {
                        stateManager.initiatePayment()
                    },
                    paymentInfo = state.paymentInfo,
                    onCompletePayment = {
                        stateManager.completePayment()
                    },
                    onCancelPayment = {
                        stateManager.cancelPayment()
                    },
                    isBonusSystemDialogOpen = state.isBonusSystemDialogOpen,
                    onOpenBonusSystemDialog = {
                        stateManager.selectCustomer(stateManager.getSampleCustomer())
                        stateManager.openBonusSystemDialog()
                    },
                    onCloseBonusSystemDialog = {
                        stateManager.closeBonusSystemDialog()
                    },
                    selectedCustomer = state.selectedCustomer,
                    modifier = Modifier.fillMaxWidth().fillMaxHeight() // Takes remaining space
                )
            }
        }
    }
}

@Composable
fun ClientScreen(
    stateManager: CashierStateManager
) {
    val state by stateManager.state
    
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            ClientBasketView(
                basket = state.basket,
                total = state.basketTotal,
                paymentInfo = state.paymentInfo,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}