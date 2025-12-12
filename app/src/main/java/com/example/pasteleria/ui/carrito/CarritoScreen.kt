package com.example.pasteleria.ui.Carrito

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pasteleria.data.model.ItemCarrito
import com.example.pasteleria.viewModel.CartViewModel

@Composable
fun CarritoScreen(
    cartViewModel: CartViewModel,
    onCheckoutClick: () -> Unit
) {
    val items by cartViewModel.cartItems.collectAsState()
    
    // Usamos remember para recalcular el total de manera eficiente
    val total = remember(items) { cartViewModel.getTotal() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Mi Carrito", 
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (items.isEmpty()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(
                    text = "El carrito está vacío",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items) { item ->
                    CartItemRow(
                        item = item,
                        onRemove = { cartViewModel.removeFromCart(item) },
                        onAdd = { cartViewModel.addToCart(item.producto) },
                        onDecrease = { cartViewModel.decrementQuantity(item) }
                    )
                    HorizontalDivider()
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección de Total y Botón Pagar
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Total:", style = MaterialTheme.typography.titleLarge)
                    Text(
                        text = "$${String.format("%.0f", total)}", // Formateo sin decimales si usas CLP
                        style = MaterialTheme.typography.titleLarge
                    )
                }
                
                Button(
                    onClick = onCheckoutClick,
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    enabled = items.isNotEmpty()
                ) {
                    Text("Finalizar Compra")
                }
            }
        }
    }
}

@Composable
fun CartItemRow(
    item: ItemCarrito,
    onRemove: () -> Unit,
    onAdd: () -> Unit,
    onDecrease: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Si quieres mostrar imagen pequeña:
        // Image(painter = painterResource(id = item.producto.imagenResId), contentDescription = null, modifier = Modifier.size(64.dp))

        Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
            Text(
                text = item.producto.nombre, 
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "$${item.producto.precio}", 
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Subtotal: $${String.format("%.0f", item.subtotal)}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Controles de cantidad
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            IconButton(onClick = onDecrease) { Icon(Icons.Default.Remove, "Disminuir") }
            Text(
                text = "${item.cantidad}",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            IconButton(onClick = onAdd) { Icon(Icons.Default.Add, "Aumentar") }
        }

        // Botón eliminar
        IconButton(onClick = onRemove) {
            Icon(Icons.Default.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error)
        }
    }
}