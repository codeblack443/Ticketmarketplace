package com.martin.ticketmarketplace.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PaymentScreen(
    eventId: Int,
    onPaymentComplete: (String) -> Unit
) {
    var selectedMethod by remember { mutableStateOf("Mpesa") }
    var phoneNumber by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var qrCode by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Choose Payment Method", style = MaterialTheme.typography.titleLarge)

        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            listOf("Mpesa", "Visa", "QR").forEach { method ->
                Button(
                    onClick = { selectedMethod = method },
                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp)
                ) {
                    Text(method)
                }
            }
        }

        when (selectedMethod) {
            "Mpesa" -> {
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("Phone Number") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        // Simulate Mpesa payment
                        onPaymentComplete("Mpesa:$phoneNumber")
                    },
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Pay with Mpesa")
                }

            }

            

            "Visa" -> {
                OutlinedTextField(
                    value = cardNumber,
                    onValueChange = { cardNumber = it },
                    label = { Text("Card Number") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = {
                        // Simulate Visa payment
                        onPaymentComplete("Visa:$cardNumber")
                    },
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Pay with Visa")
                }
            }

            "QR" -> {
                qrCode = "EVENT-$eventId-${System.currentTimeMillis()}"
                Text("Scan this QR to pay:", modifier = Modifier.padding(top = 16.dp))
                Text(qrCode, style = MaterialTheme.typography.bodyLarge)
                Button(
                    onClick = {
                        onPaymentComplete("QR:$qrCode")
                    },
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text("Confirm QR Payment")
                }
            }
        }
    }
}