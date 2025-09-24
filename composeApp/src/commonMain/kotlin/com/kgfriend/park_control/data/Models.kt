package com.kgfriend.park_control.data

import androidx.compose.runtime.Stable

@Stable
sealed class MenuItem {
    abstract val id: String
    abstract val name: String
    abstract val price: Double
    abstract val category: MenuCategory
}

@Stable
data class Ticket(
    override val id: String,
    override val name: String,
    override val price: Double,
    val eventName: String,
    val date: String,
    val seatNumber: String? = null
) : MenuItem() {
    override val category = MenuCategory.TICKETS
}

@Stable
data class Subscription(
    override val id: String,
    override val name: String,
    override val price: Double,
    val duration: String,
    val benefits: List<String>
) : MenuItem() {
    override val category = MenuCategory.SUBSCRIPTIONS
}

@Stable
data class Goods(
    override val id: String,
    override val name: String,
    override val price: Double,
    val size: String? = null,
    val color: String? = null,
    val stockQuantity: Int
) : MenuItem() {
    override val category = MenuCategory.GOODS
}

@Stable
data class NannyService(
    override val id: String,
    override val name: String,
    override val price: Double,
    val duration: String,
    val ageGroup: String
) : MenuItem() {
    override val category = MenuCategory.NANNY_SERVICES
}

@Stable
data class AdditionalService(
    override val id: String,
    override val name: String,
    override val price: Double,
    val description: String
) : MenuItem() {
    override val category = MenuCategory.ADDITIONAL_SERVICES
}

@Stable
data class BasketItem(
    val menuItem: MenuItem,
    val quantity: Int = 1,
    val notes: String = ""
) {
    val totalPrice: Double get() = menuItem.price * quantity
}

@Stable
data class PaymentInfo(
    val total: Double,
    val qrCode: String? = null,
    val isPending: Boolean = false,
    val isCompleted: Boolean = false
)

enum class MenuCategory(val displayName: String) {
    TICKETS("Sales of Tickets"),
    NANNY_SERVICES("Nanny Services"),
    SUBSCRIPTIONS("Subscriptions"),
    GOODS("Sale of Goods"),
    WAREHOUSE("Warehouse"),
    ADDITIONAL_SERVICES("Add. Services"),
    ANALYTICS("Analytics")
}

@Stable
data class Customer(
    val id: String,
    val name: String,
    val balance: Double,
    val digitalBalance: Double,
    val children: List<Child> = emptyList(),
    val subscriptions: List<CustomerSubscription> = emptyList()
)

@Stable
data class Child(
    val name: String,
    val age: Int
)

@Stable
data class CustomerSubscription(
    val id: String,
    val name: String,
    val totalVisits: Int,
    val usedVisits: Int,
    val qrCode: String
) {
    val remainingVisits: Int get() = totalVisits - usedVisits
}

@Stable
data class CashierState(
    val selectedCategory: MenuCategory = MenuCategory.TICKETS,
    val basket: List<BasketItem> = emptyList(),
    val paymentInfo: PaymentInfo? = null,
    val isClientScreenOpen: Boolean = false,
    val isBonusSystemDialogOpen: Boolean = false,
    val selectedCustomer: Customer? = null
) {
    val basketTotal: Double get() = basket.sumOf { it.totalPrice }
    val basketItemCount: Int get() = basket.sumOf { it.quantity }
}
