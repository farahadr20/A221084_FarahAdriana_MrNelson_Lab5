package com.example.a221084_farahadriana_mrnelson_lab5.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a221084_farahadriana_mrnelson_lab5.R
import com.example.a221084_farahadriana_mrnelson_lab5.data.CupcakeOrder
import com.example.a221084_farahadriana_mrnelson_lab5.ui.theme.CupcakeTheme

/**
 * Dedicated Order History screen showing all saved orders from Room.
 * Users can delete individual orders.
 */
@Composable
fun OrderHistoryScreen(
    orderHistory: List<CupcakeOrder>,
    onDeleteOrder: (CupcakeOrder) -> Unit,
    modifier: Modifier = Modifier
) {
    if (orderHistory.isEmpty()) {
        // Empty state
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "No orders yet!",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Place an order and it will appear here.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(dimensionResource(R.dimen.padding_medium)),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(orderHistory) { order ->
                OrderHistoryCard(
                    order = order,
                    onDelete = { onDeleteOrder(order) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

/**
 * Card displaying a single saved order with a delete button.
 */
@Composable
fun OrderHistoryCard(
    order: CupcakeOrder,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${order.quantity}x ${order.flavor}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Pickup: ${order.date}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = order.price,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete order",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderHistoryScreenPreview() {
    CupcakeTheme {
        OrderHistoryScreen(
            orderHistory = listOf(
                CupcakeOrder(1, 6, "Chocolate", "Mon Jan 1", "\$15.00"),
                CupcakeOrder(2, 12, "Vanilla", "Tue Jan 2", "\$24.00"),
                CupcakeOrder(3, 1, "Red Velvet", "Wed Jan 3", "\$5.00")
            ),
            onDeleteOrder = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun OrderHistoryEmptyPreview() {
    CupcakeTheme {
        OrderHistoryScreen(
            orderHistory = emptyList(),
            onDeleteOrder = {}
        )
    }
}