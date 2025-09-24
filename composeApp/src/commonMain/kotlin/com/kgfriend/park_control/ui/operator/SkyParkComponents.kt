package com.kgfriend.park_control.ui.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.kgfriend.park_control.data.*
import com.kgfriend.park_control.utils.formatCurrency

// SKYPARK Brand Colors
val SkyParkBlue = Color(0xFF007AFF)
val SkyParkLightBlue = Color(0xFF5AA9F5)
val SkyParkBackground = Color(0xFFF8F9FA)
val SkyParkCardBackground = Color.White
val SkyParkTextPrimary = Color(0xFF1D1D1F)
val SkyParkTextSecondary = Color(0xFF6E6E73)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    stateManager: CashierStateManager,
    onOpenClientScreen: () -> Unit,
    onCloseClientScreen: () -> Unit
) {
    val state by stateManager.state
    
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SKYPARK",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = SkyParkBlue
            )
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (state.isClientScreenOpen) {
                    Button(
                        onClick = { stateManager.closeClientScreen() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF3B30))
                    ) {
                        Text("Close Client Screen")
                    }
                } else {
                    Button(
                        onClick = { stateManager.openClientScreen() },
                        colors = ButtonDefaults.buttonColors(containerColor = SkyParkBlue)
                    ) {
                        Text("Open Client Screen")
                    }
                }
            }
        }
    }
}

@Composable
fun SkyParkNavigationPanel(
    selectedCategory: MenuCategory,
    onCategorySelected: (MenuCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            val categories = listOf(
                MenuCategory.TICKETS to (Icons.Default.ConfirmationNumber to "Билеты"),
                MenuCategory.NANNY_SERVICES to (Icons.Default.ChildCare to "Услуги няни"),
                MenuCategory.ADDITIONAL_SERVICES to (Icons.Default.MiscellaneousServices to "Доп. услуги"),
                MenuCategory.SUBSCRIPTIONS to (Icons.Default.CardMembership to "Абонементы"),
                MenuCategory.GOODS to (Icons.Default.ShoppingBag to "Продажа товаров"),
                MenuCategory.WAREHOUSE to (Icons.Default.Inventory to "Управление заказами")
            )
            
            categories.forEach { (category, iconAndText) ->
                val (icon, text) = iconAndText
                SkyParkNavigationItem(
                    icon = icon,
                    text = text,
                    isSelected = selectedCategory == category,
                    onClick = { onCategorySelected(category) }
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
private fun SkyParkNavigationItem(
    icon: ImageVector,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        color = if (isSelected) SkyParkBlue.copy(alpha = 0.1f) else Color.Transparent,
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = if (isSelected) SkyParkBlue else SkyParkTextSecondary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                fontSize = 10.sp,
                fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                color = if (isSelected) SkyParkBlue else SkyParkTextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun SkyParkContentArea(
    category: MenuCategory,
    onAddToBasket: (MenuItem, Int, String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SkyParkBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            when (category) {
                MenuCategory.TICKETS -> {
                    // Special layout for tickets
                    TicketsContentArea(onAddToBasket = onAddToBasket)
                }
                else -> {
                    Text(
                        text = when (category) {
                            MenuCategory.NANNY_SERVICES -> "Услуги няни"
                            MenuCategory.SUBSCRIPTIONS -> "Абонементы"
                            MenuCategory.GOODS -> "Продажа товаров"
                            MenuCategory.WAREHOUSE -> "Управление заказами"
                            MenuCategory.ADDITIONAL_SERVICES -> "Дополнительные услуги"
                            MenuCategory.ANALYTICS -> "Аналитика"
                            else -> ""
                        },
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = SkyParkTextPrimary,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    val items = SampleData.getItemsByCategory(category)
                    
                    if (items.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Элементы скоро появятся",
                                color = SkyParkTextSecondary,
                                fontSize = 16.sp
                            )
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Adaptive(minSize = 280.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(items) { item ->
                                SkyParkMenuItemCard(
                                    item = item,
                                    onAddToBasket = { quantity, notes ->
                                        onAddToBasket(item, quantity, notes)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TicketsContentArea(
    onAddToBasket: (MenuItem, Int, String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Create sample ticket items
        val ticketItems = listOf(
            Ticket(
                id = "T001",
                name = "Билет \"Малыш\"", 
                price = 490.0, 
                eventName = "Детский абонемент",
                date = "3 месяца",
                seatNumber = null
            ),
            Ticket(
                id = "T002",
                name = "Билет \"Школьник\"", 
                price = 490.0, 
                eventName = "Школьный абонемент",
                date = "3 месяца",
                seatNumber = null
            ),
            Ticket(
                id = "T003",
                name = "Билет \"Взрослый\"", 
                price = 490.0, 
                eventName = "Взрослый абонемент",
                date = "3 месяца",
                seatNumber = null
            )
        )
        
        // Horizontal row of ticket cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ticketItems.forEach { item ->
                TicketCard(
                    item = item,
                    onAddToBasket = { quantity, notes ->
                        onAddToBasket(item, quantity, notes)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun TicketCard(
    item: MenuItem,
    onAddToBasket: (Int, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var quantity by remember { mutableIntStateOf(1) }

    // Reusable colors (adjust to your theme)
    val lightBlue = SkyParkLightBlue
    val blue = SkyParkBlue
    val textPrimary = SkyParkTextPrimary
    val textSecondary = SkyParkTextSecondary
    val cardShape = RoundedCornerShape(20.dp)
    val panelShape = RoundedCornerShape(16.dp)

    // Nice soft gradient for the outer stroke
    val borderBrush = Brush.linearGradient(
        colors = listOf(Color(0xFF6EC3FF), Color(0xFF8EA6FF)),
        start = Offset.Zero,
        end = Offset.Infinite
    )

    Box(modifier = modifier.padding(16.dp)) {
        // Outer gradient border
        Card(
            shape = cardShape,
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            border = androidx.compose.foundation.BorderStroke(2.dp, borderBrush),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {

                // Title (age range)
                Text(
                    text = "от 1 до 5 лет",
                    color = textPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.height(14.dp))

                // INNER LIGHT PANEL
                Surface(
                    color = Color(0xFFF5F6F8),
                    shape = panelShape,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp,
                    modifier = Modifier.fillMaxWidth(),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x15000000))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            text = "Абонемент на 3 месяца",
                            color = textPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "490с",
                                color = textPrimary,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )

                            QuantityStepper(
                                value = quantity,
                                onDec = { if (quantity > 1) quantity-- },
                                onInc = { quantity++ }
                            )
                        }
                    }
                }

                // If you still want the action button — keep it, else remove this block.
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = { onAddToBasket(quantity, "") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = blue)
                ) {
                    Text("Добавить", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
        }

        // Top-left HEX BADGE overlapping the card
        HexBadge(
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 12.dp, y = (-30).dp) // nudge to overlap nicely
        ) {
            // Your icon inside the hex (SVG/bitmap recommended)
            Icon(
                imageVector = Icons.Default.ConfirmationNumber,
                contentDescription = null,
                tint = blue,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

/* ------------ Helpers ------------- */

@Composable
private fun QuantityStepper(
    value: Int,
    onDec: () -> Unit,
    onInc: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(28.dp))
            .background(Color.White)
            .border(
                width = 2.dp,
                color = Color(0x1A000000),
                shape = RoundedCornerShape(28.dp)
            )
            .height(40.dp)
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RoundIconButton("−", onClick = onDec)
        Text(
            text = value.toString(),
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = SkyParkTextPrimary,
            modifier = Modifier.padding(horizontal = 10.dp)
        )
        RoundIconButton("+", onClick = onInc)
    }
}

@Composable
private fun RoundIconButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(Color(0xFFF0F0F0))
            .border(1.dp, Color(0x22000000), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SkyParkTextPrimary)
    }
}

/** Simple hexagon shape + gradient ring like in the mock */
private object HexagonShape : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        // regular hexagon path
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.25f, 0f)
            lineTo(w * 0.75f, 0f)
            lineTo(w, h * 0.5f)
            lineTo(w * 0.75f, h)
            lineTo(w * 0.25f, h)
            lineTo(0f, h * 0.5f)
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
private fun HexBadge(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val ringBrush = Brush.linearGradient(
        listOf(Color(0xFF6EC3FF), Color(0xFF8EA6FF))
    )
    Box(
        modifier = modifier
            .size(54.dp)
            .drawBehind {
                // outer soft glow
                drawPath(
                    path = (HexagonShape.createOutline(size, LayoutDirection.Ltr, Density(1f)) as Outline.Generic).path,
                    brush = ringBrush,
                    alpha = 0.35f
                )
            }
            .padding(3.dp) // ring thickness
            .background(Color.White, HexagonShape)
            .border(2.dp, ringBrush, HexagonShape),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
                .background(Color(0xFFF5FBFF), HexagonShape),
            contentAlignment = Alignment.Center,
            content = content
        )
    }
}

@Composable
fun PaymentMethodIcon(icon: ImageVector, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color(0xFFF0F0F0), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = SkyParkTextSecondary,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = SkyParkTextSecondary,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun SkyParkMenuItemCard(
    item: MenuItem,
    onAddToBasket: (Int, String) -> Unit
) {
    var quantity by remember { mutableIntStateOf(1) }
    var notes by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SkyParkCardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = item.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = SkyParkTextPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Описание товара",
                fontSize = 14.sp,
                color = SkyParkTextSecondary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = "${item.price.formatCurrency()} сом",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = SkyParkBlue,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { if (quantity > 1) quantity-- },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Default.Remove,
                            contentDescription = "Decrease quantity",
                            tint = SkyParkBlue
                        )
                    }

                    Text(
                        text = quantity.toString(),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    IconButton(
                        onClick = { quantity++ },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Increase quantity",
                            tint = SkyParkBlue
                        )
                    }
                }

                Button(
                    onClick = { onAddToBasket(quantity, notes) },
                    colors = ButtonDefaults.buttonColors(containerColor = SkyParkBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Добавить", fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun SkyParkBasketItem(
    basketItem: BasketItem,
    onUpdateQuantity: (String, Int) -> Unit,
    onRemoveItem: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            // Top section with quantity tag and delete button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                // Blue quantity tag
                Surface(
                    color = SkyParkBlue,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "+${basketItem.quantity} шт",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
                
                // Red trash icon
                IconButton(
                    onClick = { onRemoveItem("${basketItem.menuItem.name}-${basketItem.quantity}") },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Remove item",
                        tint = Color(0xFFFF3B30),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Item name
            Text(
                text = basketItem.menuItem.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = SkyParkTextPrimary
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Price
            Text(
                text = "${basketItem.totalPrice.formatCurrency()} сом",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = SkyParkBlue
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Customer ID with icon
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = SkyParkBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "12278 12278 12258",
                    fontSize = 12.sp,
                    color = SkyParkBlue
                )
                
                // X button for customer ID
                IconButton(
                    onClick = { },
                    modifier = Modifier.size(16.dp)
                ) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = null,
                        tint = Color(0xFFFF3B30),
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Birthday toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "День рождения",
                    fontSize = 14.sp,
                    color = SkyParkTextPrimary
                )
                
                Switch(
                    checked = true,
                    onCheckedChange = { },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = SkyParkBlue,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color.Gray
                    )
                )
            }
        }
    }
}

@Composable
fun SkyParkBasketPanel(
    basket: List<BasketItem>,
    total: Double,
    onUpdateQuantity: (String, Int) -> Unit,
    onRemoveItem: (String) -> Unit,
    onClearBasket: () -> Unit,
    onInitiatePayment: () -> Unit,
    paymentInfo: PaymentInfo?,
    onCompletePayment: () -> Unit,
    onCancelPayment: () -> Unit,
    isBonusSystemDialogOpen: Boolean,
    onOpenBonusSystemDialog: () -> Unit,
    onCloseBonusSystemDialog: () -> Unit,
    selectedCustomer: Customer?,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        // Two Column Layout
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Left Column - Basket Items
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = "Корзина (${basket.size})",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = SkyParkTextPrimary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                if (basket.isEmpty()) {
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Корзина пуста",
                            color = SkyParkTextSecondary,
                            textAlign = TextAlign.Center,
                            fontSize = 14.sp
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(basket) { basketItem ->
                            SkyParkBasketItem(
                                basketItem = basketItem,
                                onUpdateQuantity = onUpdateQuantity,
                                onRemoveItem = onRemoveItem
                            )
                        }
                    }
                }
            }
            
            // Right Column - Order Details & Payment
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                // SKYPARK Header
                Text(
                    text = "** SKYPARK **",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = SkyParkTextPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Scrollable content above "Итого к оплате"
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Order Details
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Филиал: VEFA", fontSize = 14.sp, color = SkyParkTextPrimary, fontWeight = FontWeight.Normal)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("07 май, 2025 • 09:35", fontSize = 14.sp, color = SkyParkTextPrimary, fontWeight = FontWeight.Normal)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Заказ ID: 123456789", fontSize = 14.sp, color = SkyParkTextPrimary, fontWeight = FontWeight.Normal)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Клиент Баланча Баланчаева", fontSize = 14.sp, color = SkyParkTextPrimary, fontWeight = FontWeight.Normal)
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Dashed divider
                    Text(
                        text = "- - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -",
                        fontSize = 14.sp,
                        color = SkyParkTextSecondary.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth(),
                        letterSpacing = 1.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Items List
                    if (basket.isNotEmpty()) {
                        basket.forEach { item ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Билет от 3х лет ${item.quantity} х ${item.menuItem.price.toInt()} сом",
                                    fontSize = 14.sp,
                                    color = SkyParkTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${item.totalPrice.toInt()} сом",
                                    fontSize = 14.sp,
                                    color = SkyParkTextPrimary,
                                    textAlign = TextAlign.End
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Another dashed divider
                    Text(
                        text = "- - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -",
                        fontSize = 14.sp,
                        color = SkyParkTextSecondary.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth(),
                        letterSpacing = 1.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Price Breakdown
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Сумма", fontSize = 14.sp, color = SkyParkTextPrimary)
                            Text("1180 сом", fontSize = 14.sp, color = SkyParkTextPrimary, textAlign = TextAlign.End)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Скидка", fontSize = 14.sp, color = SkyParkTextPrimary)
                            Text("80 сом", fontSize = 14.sp, color = SkyParkTextPrimary, textAlign = TextAlign.End)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("НДС (12%)", fontSize = 14.sp, color = SkyParkTextPrimary)
                            Text("14 сом", fontSize = 14.sp, color = SkyParkTextPrimary, textAlign = TextAlign.End)
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Final dashed divider
                        Text(
                            text = "- - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -",
                            fontSize = 14.sp,
                            color = SkyParkTextSecondary.copy(alpha = 0.6f),
                            modifier = Modifier.fillMaxWidth(),
                            letterSpacing = 1.sp
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Fixed bottom section - Total and Payment
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Итого к оплате", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SkyParkTextPrimary)
                        Text("1056 сом", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SkyParkTextPrimary, textAlign = TextAlign.End)
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Payment Section
                    when {
                        paymentInfo?.isPending == true -> {
                            Column {
                                Button(
                                    onClick = onCompletePayment,
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34C759)),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Подтвердить оплату", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                OutlinedButton(
                                    onClick = onCancelPayment,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Отменить")
                                }
                            }
                        }
                        paymentInfo?.isCompleted == true -> {
                            Button(
                                onClick = onClearBasket,
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = SkyParkBlue),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Новый заказ", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                        else -> {
                            Column {
                                // Bonus System Button
                                Button(
                                    onClick = onOpenBonusSystemDialog,
                                    modifier = Modifier.fillMaxWidth().height(48.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = SkyParkBlue),
                                    shape = RoundedCornerShape(24.dp)
                                ) {
                                    Text("Бонусная система", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(Icons.Default.CreditCard, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                // Payment Method Icons
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    PaymentMethodIcon(Icons.Default.QrCode, "QR-код")
                                    PaymentMethodIcon(Icons.Default.Money, "наличные")
                                    PaymentMethodIcon(Icons.Default.CreditCard, "Картой")
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Button(
                                    onClick = onInitiatePayment,
                                    modifier = Modifier.fillMaxWidth().height(48.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D2D2D)),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text("Подтвердить", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    // Show bonus system dialog when requested
    if (isBonusSystemDialogOpen) {
        BonusSystemDialog(
            customer = selectedCustomer,
            onDismiss = onCloseBonusSystemDialog
        )
    }
}

@Composable
fun BonusSystemDialog(
    customer: Customer?,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false
        )
    ) {
        Card(
            modifier = Modifier
                .size(900.dp, 700.dp)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            var selectedTab by remember { mutableIntStateOf(0) }
            val tabs = listOf("Билеты", "Сертификат", "Абонементы")
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Header with tabs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    tabs.forEachIndexed { index, title ->
                        Button(
                            onClick = { selectedTab = index },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedTab == index) SkyParkBlue else Color.Transparent,
                                contentColor = if (selectedTab == index) Color.White else SkyParkTextSecondary
                            ),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                if (customer != null) {
                    Row(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // Left side - Customer info
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            CustomerProfile(customer = customer)
                        }
                        
                        Spacer(modifier = Modifier.width(24.dp))
                        
                        // Right side - Tab content
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            when (selectedTab) {
                                0 -> TicketsTab(customer = customer)
                                1 -> CertificateTab(customer = customer)
                                2 -> SubscriptionsTab(customer = customer)
                            }
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Клиент не выбран",
                            color = SkyParkTextSecondary,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomerProfile(customer: Customer) {
    Column {
        // Avatar and name section
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color(0xFFF0F0F0), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = SkyParkTextSecondary,
                    modifier = Modifier.size(32.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = customer.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = SkyParkTextPrimary
                )
                Text(
                    text = customer.id,
                    fontSize = 14.sp,
                    color = SkyParkTextSecondary
                )
            }
        }
        
        // Balance section
        Text(
            text = "Баланс",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = SkyParkTextPrimary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            // Digital balance
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF34C759).copy(alpha = 0.1f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Default.AccountBalanceWallet,
                        contentDescription = null,
                        tint = Color(0xFF34C759),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${customer.digitalBalance.formatCurrency()}₸",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SkyParkTextPrimary
                    )
                }
            }
            
            // Physical balance
            Card(
                colors = CardDefaults.cardColors(containerColor = SkyParkBlue.copy(alpha = 0.1f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Default.CreditCard,
                        contentDescription = null,
                        tint = SkyParkBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${customer.balance.formatCurrency()}₸",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = SkyParkTextPrimary
                    )
                }
            }
        }
        
        // Children section
        if (customer.children.isNotEmpty()) {
            Text(
                text = "Дети",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = SkyParkTextPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(customer.children) { child ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFF0F0F0), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.ChildCare,
                                contentDescription = null,
                                tint = SkyParkTextSecondary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = child.name,
                            fontSize = 12.sp,
                            color = SkyParkTextPrimary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TicketsTab(customer: Customer) {
    Column {
        if (customer.subscriptions.isNotEmpty()) {
            customer.subscriptions.forEach { subscription ->
                SubscriptionCard(subscription = subscription)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Number pad and amount entry
        BonusAmountEntry()
    }
}

@Composable
private fun CertificateTab(customer: Customer) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Сертификаты скоро будут доступны",
            color = SkyParkTextSecondary,
            fontSize = 16.sp
        )
    }
}

@Composable
private fun SubscriptionsTab(customer: Customer) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Абонементы скоро будут доступны",
            color = SkyParkTextSecondary,
            fontSize = 16.sp
        )
    }
}

@Composable
private fun SubscriptionCard(subscription: CustomerSubscription) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = subscription.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = SkyParkTextPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            // Visit tracking circles
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                repeat(subscription.totalVisits) { index ->
                    val isUsed = index < subscription.usedVisits
                    val isNext = index == subscription.usedVisits
                    
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(
                                color = when {
                                    isUsed -> Color(0xFFFF3B30)
                                    isNext -> Color(0xFF34C759)
                                    else -> Color(0xFFE5E5E7)
                                },
                                shape = CircleShape
                            )
                            .border(
                                width = if (isNext) 2.dp else 0.dp,
                                color = Color(0xFF34C759),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (index + 1).toString(),
                            color = if (isUsed || isNext) Color.White else SkyParkTextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            // QR Code placeholder
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFFE5E5E7), RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.QrCode,
                        contentDescription = null,
                        tint = SkyParkTextSecondary,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Text(
                    text = "1 000 ₸",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = SkyParkBlue
                )
            }
        }
    }
}

@Composable
private fun BonusAmountEntry() {
    var amount by remember { mutableStateOf("80") }
    
    Column {
        Text(
            text = "Списать",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = SkyParkTextPrimary,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Number pad
        val numbers = listOf(
            listOf("7", "8", "9"),
            listOf("4", "5", "6"),
            listOf("1", "2", "3"),
            listOf(".", "0", "⌫")
        )
        
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            numbers.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    row.forEach { number ->
                        Button(
                            onClick = {
                                when (number) {
                                    "⌫" -> if (amount.isNotEmpty()) amount = amount.dropLast(1)
                                    "." -> if (!amount.contains(".")) amount += number
                                    else -> amount += number
                                }
                            },
                            modifier = Modifier
                                .size(60.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFF0F0F0),
                                contentColor = SkyParkTextPrimary
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            if (number == "⌫") {
                                Icon(
                                    Icons.Default.Backspace,
                                    contentDescription = "Delete",
                                    modifier = Modifier.size(20.dp)
                                )
                            } else {
                                Text(
                                    text = number,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Confirm button
            Button(
                onClick = { /* Handle bonus deduction */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D2D2D)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(
                    text = "Начислить",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White
                )
            }
        }
    }
}