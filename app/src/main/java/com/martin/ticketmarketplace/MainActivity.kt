package com.martin.ticketmarketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.data.Ticket
import com.martin.ticketmarketplace.screens.EventDetailScreen
import com.martin.ticketmarketplace.screens.EventListScreen
import com.martin.ticketmarketplace.screens.PaymentScreen
import com.martin.ticketmarketplace.screens.navigation.Screen
import com.martin.ticketmarketplace.ui.theme.TicketmarketplaceTheme
import com.martin.ticketmarketplace.viewmodel.EventViewModel
import com.martin.ticketmarketplace.viewmodel.TicketViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)
        val eventViewModel = EventViewModel(db.eventDao())
        val ticketViewModel = TicketViewModel(db.ticketDao(), userId = 1)

        setContent {
            TicketmarketplaceTheme {
                val coroutineScope = rememberCoroutineScope()
                var selectedEvent by remember { mutableStateOf<Event?>(null) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (selectedEvent == null) {
                        EventListScreen(
                            viewModel = eventViewModel,
                            onEventSelected = { selectedEvent = it },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        EventDetailScreen(
                            event = selectedEvent!!,
                            onPurchaseConfirmed = { paymentInfo ->
                                val ticket = Ticket(
                                    eventId = selectedEvent!!.id,
                                    userId = 1,
                                    qrCodeUrl = paymentInfo,
                                    paymentMethod = paymentInfo.split(":")[0],
                                    purchaseDate = System.currentTimeMillis()
                                )
                                coroutineScope.launch {
                                    ticketViewModel.addTicket(ticket)
                                    selectedEvent = null
                                }
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
                setContent {
                    TicketmarketplaceTheme {
                        val navController = rememberNavController()
                        val coroutineScope = rememberCoroutineScope()
                        var selectedEvent by remember { mutableStateOf<Event?>(null) }

                        NavHost(navController, startDestination = Screen.EventList.route) {
                            composable(Screen.EventList.route) {
                                EventListScreen(
                                    viewModel = eventViewModel,
                                    onEventSelected = {
                                        selectedEvent = it
                                        navController.navigate(Screen.EventDetail.route)
                                    }
                                )
                            }
                            composable(Screen.EventDetail.route) {
                                selectedEvent?.let { event ->
                                    EventDetailScreen(
                                        event = event,
                                        onBuyClicked = {
                                            navController.navigate(Screen.Payment.route)
                                        }
                                    )
                                }
                            }
                            composable(Screen.Payment.route) {
                                selectedEvent?.let { event ->
                                    PaymentScreen(
                                        event = event,
                                        onPaymentConfirmed = { qrCodeUrl ->
                                            val ticket = Ticket(
                                                eventId = event.id,
                                                userId = 1,
                                                qrCodeUrl = qrCodeUrl,
                                                paymentMethod = "M-Pesa",
                                                purchaseDate = System.currentTimeMillis()
                                            )
                                            coroutineScope.launch {
                                                ticketViewModel.addTicket(ticket)
                                                navController.navigate(Screen.Confirmation.route)
                                            }
                                        }
                                    )
                                }
                            }
                            composable(Screen.Confirmation.route) {
                                ConfirmationScreen(onDone = {
                                    selectedEvent = null
                                    navController.popBackStack(Screen.EventList.route, inclusive = false)
                                })
                            }
                        }
                    }
                }
            }
        }
    }
}