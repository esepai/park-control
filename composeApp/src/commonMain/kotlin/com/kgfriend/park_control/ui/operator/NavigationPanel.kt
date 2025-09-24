package com.kgfriend.park_control.ui.operator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.CardMembership
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Warehouse
import androidx.compose.material.icons.filled.MiscellaneousServices
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.kgfriend.park_control.data.MenuCategory

@Composable
fun NavigationPanel(
    selectedCategory: MenuCategory,
    onCategorySelected: (MenuCategory) -> Unit,
    isClientScreenOpen: Boolean,
    onOpenClientScreen: () -> Unit,
    onCloseClientScreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "POS System",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Client Screen Controls
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Client Display",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                if (isClientScreenOpen) {
                    Button(
                        onClick = onCloseClientScreen,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Icon(Icons.Default.Close, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Close Client Screen")
                    }
                } else {
                    Button(
                        onClick = onOpenClientScreen,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Tv, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Open Client Screen")
                    }
                }
            }
        }
        
        // Navigation Menu
        Text(
            text = "Menu Categories",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        MenuCategory.values().forEach { category ->
            NavigationItem(
                category = category,
                isSelected = category == selectedCategory,
                onClick = { onCategorySelected(category) },
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Composable
private fun NavigationItem(
    category: MenuCategory,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }
    
    val contentColor = if (isSelected) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    
    val icon = when (category) {
        MenuCategory.TICKETS -> Icons.Default.ConfirmationNumber
        MenuCategory.NANNY_SERVICES -> Icons.Default.ChildCare
        MenuCategory.SUBSCRIPTIONS -> Icons.Default.CardMembership
        MenuCategory.GOODS -> Icons.Default.ShoppingBag
        MenuCategory.WAREHOUSE -> Icons.Default.Warehouse
        MenuCategory.ADDITIONAL_SERVICES -> Icons.Default.MiscellaneousServices
        MenuCategory.ANALYTICS -> Icons.Default.Analytics
    }
    
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = category.displayName,
            style = MaterialTheme.typography.bodyMedium,
            color = contentColor
        )
    }
}
