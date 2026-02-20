package com.martin.ticketmarketplace.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.viewmodel.EventViewModel

@Composable
fun EventListScreen(
    viewModel: EventViewModel,
    onEventSelected: (Event) -> Unit,
    modifier: Modifier = Modifier
) {
    val events by viewModel.verifiedEvents.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Upcoming Events", style = MaterialTheme.typography.titleLarge)

        LazyColumn(modifier = Modifier.fillMaxSize().padding(top = 8.dp)) {
            items(events.size) { index ->
                EventListItem(event = events[index], onClick = { onEventSelected(events[index]) })
            }
        }
    }
}

@Composable
fun EventListItem(event: Event, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(event.name, style = MaterialTheme.typography.titleMedium)
            Text("Venue: ${event.venue}")
            Text("KES ${event.price}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}