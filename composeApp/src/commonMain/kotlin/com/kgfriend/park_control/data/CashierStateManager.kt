package com.kgfriend.park_control.data

import androidx.compose.runtime.*


class CashierStateManager {
    private val _state = mutableStateOf(CashierState())
    val state: State<CashierState> = _state
    
    fun updateSelectedCategory(category: MenuCategory) {
        _state.value = _state.value.copy(selectedCategory = category)
    }
    
    fun addToBasket(item: MenuItem, quantity: Int = 1, notes: String = "") {
        val currentBasket = _state.value.basket.toMutableList()
        val existingIndex = currentBasket.indexOfFirst { it.menuItem.id == item.id }
        
        if (existingIndex >= 0) {
            // Update existing item
            val existingItem = currentBasket[existingIndex]
            currentBasket[existingIndex] = existingItem.copy(
                quantity = existingItem.quantity + quantity,
                notes = notes.ifEmpty { existingItem.notes }
            )
        } else {
            // Add new item
            currentBasket.add(BasketItem(item, quantity, notes))
        }
        
        _state.value = _state.value.copy(basket = currentBasket)
    }
    
    fun removeFromBasket(itemId: String) {
        val updatedBasket = _state.value.basket.filter { it.menuItem.id != itemId }
        _state.value = _state.value.copy(basket = updatedBasket)
    }
    
    fun updateBasketItemQuantity(itemId: String, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromBasket(itemId)
            return
        }
        
        val updatedBasket = _state.value.basket.map { basketItem ->
            if (basketItem.menuItem.id == itemId) {
                basketItem.copy(quantity = newQuantity)
            } else {
                basketItem
            }
        }
        _state.value = _state.value.copy(basket = updatedBasket)
    }
    
    fun clearBasket() {
        _state.value = _state.value.copy(basket = emptyList(), paymentInfo = null)
    }
    
    fun initiatePayment() {
        val total = _state.value.basketTotal
        if (total > 0) {
            val qrCode = generateQRCode(total)
            val paymentInfo = PaymentInfo(
                total = total,
                qrCode = qrCode,
                isPending = true
            )
            _state.value = _state.value.copy(paymentInfo = paymentInfo)
        }
    }
    
    fun completePayment() {
        _state.value = _state.value.copy(
            paymentInfo = _state.value.paymentInfo?.copy(
                isPending = false,
                isCompleted = true
            )
        )
    }
    
    fun cancelPayment() {
        _state.value = _state.value.copy(paymentInfo = null)
    }
    
    fun openClientScreen() {
        _state.value = _state.value.copy(isClientScreenOpen = true)
    }
    
    fun closeClientScreen() {
        _state.value = _state.value.copy(isClientScreenOpen = false)
    }
    
    fun openBonusSystemDialog() {
        _state.value = _state.value.copy(isBonusSystemDialogOpen = true)
    }
    
    fun closeBonusSystemDialog() {
        _state.value = _state.value.copy(isBonusSystemDialogOpen = false)
    }
    
    fun selectCustomer(customer: Customer) {
        _state.value = _state.value.copy(selectedCustomer = customer)
    }
    
    private fun generateQRCode(amount: Double): String {
        // In a real app, this would generate an actual QR code
        // For demo purposes, we'll return a placeholder
        return "QR_CODE_${amount}_${kotlin.random.Random.nextLong()}"
    }
    
    // Sample customer data for demo
    fun getSampleCustomer(): Customer {
        return Customer(
            id = "ID88392",
            name = "Ariza Azamat",
            balance = 15947.0,
            digitalBalance = 15947.0,
            children = listOf(
                Child("Алиша", 8),
                Child("Азан", 6),
                Child("Балзан", 4)
            ),
            subscriptions = listOf(
                CustomerSubscription(
                    id = "sub1",
                    name = "Абонемент 10 посещений",
                    totalVisits = 10,
                    usedVisits = 5,
                    qrCode = "QR123456789"
                )
            )
        )
    }
}
