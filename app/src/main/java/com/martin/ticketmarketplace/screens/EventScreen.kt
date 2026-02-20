package com.martin.ticketmarketplace.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.viewmodel.EventViewModel

@Composable
fun EventScreen(viewModel: EventViewModel) {
    val events by viewModel.verifiedEvents.collectAsState()

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(events.size) { index ->
            EventCard(event = events[index])
        }
    }
}

@Composable
fun EventCard(event: Event) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = event.name, style = MaterialTheme.typography.titleLarge)
            Text(text = "Venue: ${event.venue}")
            Text(text = "Price: KES ${event.price}")
            Text(text = "Environment: ${event.environment}")
            Text(text = "Parking: ${event.parkingInfo}")
        }
    }
}