package com.kgfriend.park_control.ui.operator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kgfriend.park_control.data.*

@Composable
fun ContentArea(
    category: MenuCategory,
    onAddToBasket: (MenuItem, Int, String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {
        // Header
        Text(
            text = category.displayName,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        if (category == MenuCategory.ANALYTICS) {
            AnalyticsView(modifier = Modifier.fillMaxSize())
        } else {
            val items = SampleData.getItemsByCategory(category)
            
            if (items.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No items available in this category",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(280.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(items) { item ->
                        ItemCard(
                            item = item,
                            onAddToBasket = onAddToBasket
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ItemCard(
    item: MenuItem,
    onAddToBasket: (MenuItem, Int, String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            when (item) {
                is Ticket -> {
                    Text("Event: ${item.eventName}", style = MaterialTheme.typography.bodySmall)
                    Text("Date: ${item.date}", style = MaterialTheme.typography.bodySmall)
                    item.seatNumber?.let { Text("Seat: $it", style = MaterialTheme.typography.bodySmall) }
                }
                is Subscription -> {
                    Text("Duration: ${item.duration}", style = MaterialTheme.typography.bodySmall)
                    Text("Benefits: ${item.benefits.take(2).joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                }
                is Goods -> {
                    item.size?.let { Text("Size: $it", style = MaterialTheme.typography.bodySmall) }
                    item.color?.let { Text("Color: $it", style = MaterialTheme.typography.bodySmall) }
                    Text("Stock: ${item.stockQuantity}", style = MaterialTheme.typography.bodySmall)
                }
                is NannyService -> {
                    Text("Duration: ${item.duration}", style = MaterialTheme.typography.bodySmall)
                    Text("Age Group: ${item.ageGroup}", style = MaterialTheme.typography.bodySmall)
                }
                is AdditionalService -> {
                    Text(item.description, style = MaterialTheme.typography.bodySmall)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$${item.price}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                
                Button(
                    onClick = { showDialog = true },
                    modifier = Modifier.size(48.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add to basket")
                }
            }
        }
    }
    
    if (showDialog) {
        AddToBasketDialog(
            item = item,
            onDismiss = { showDialog = false },
            onConfirm = { quantity, notes ->
                onAddToBasket(item, quantity, notes)
                showDialog = false
            }
        )
    }
}

@Composable
private fun AddToBasketDialog(
    item: MenuItem,
    onDismiss: () -> Unit,
    onConfirm: (Int, String) -> Unit
) {
    var quantity by remember { mutableStateOf(1) }
    var notes by remember { mutableStateOf("") }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add to Basket") },
        text = {
            Column {
                Text("${item.name} - $${item.price}")
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Quantity:", style = MaterialTheme.typography.labelMedium)
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { if (quantity > 1) quantity-- }) {
                        Text("-")
                    }
                    Text("$quantity", modifier = Modifier.padding(horizontal = 16.dp))
                    TextButton(onClick = { quantity++ }) {
                        Text("+")
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (optional)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(quantity, notes) }) {
                Text("Add ($${item.price * quantity})")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
private fun AnalyticsView(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {
        Text(
            text = "Sales Analytics",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Today's Sales", style = MaterialTheme.typography.titleMedium)
                Text("$1,250.00", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Items Sold: 45", style = MaterialTheme.typography.bodyLarge)
                Text("Transactions: 23", style = MaterialTheme.typography.bodyLarge)
                Text("Average Sale: $54.35", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
