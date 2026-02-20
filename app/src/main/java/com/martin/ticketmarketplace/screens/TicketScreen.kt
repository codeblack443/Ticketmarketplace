package com.martin.ticketmarketplace.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.martin.ticketmarketplace.data.Ticket
import com.martin.ticketmarketplace.viewmodel.TicketViewModel

@Composable
fun TicketScreen(viewModel: TicketViewModel) {
    val tickets by viewModel.tickets.collectAsState()

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(tickets.size) { index ->
            TicketCard(ticket = tickets[index])
        }
    }
}

@Composable
fun TicketCard(ticket: Ticket) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Event ID: ${ticket.eventId}")
            Text("Payment Method: ${ticket.paymentMethod}")
            Text("Purchase Date: ${ticket.purchaseDate}")
        }
    }
}
