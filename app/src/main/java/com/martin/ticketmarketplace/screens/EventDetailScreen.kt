package com.martin.ticketmarketplace.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.screens.PaymentScreen

@Composable
fun EventDetailScreen(
    event: Event,
    onPurchaseConfirmed: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    var showPayment by remember { mutableStateOf(false) }

    val venueLocation = remember {
        // Replace with actual coordinates from event.mapUrl if available
        LatLng(-1.2921, 36.8219) // Example: Nairobi
    }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(venueLocation, 15f)
    }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(event.name, style = MaterialTheme.typography.titleLarge)
        Text("Venue: ${event.venue}")
        Text("Date: ${event.dateStart} to ${event.dateEnd}")
        Text("Price: KES ${event.price}")
        Text("Environment: ${event.environment}")
        Text("Parking: ${event.parkingInfo}")
        Text("Nearest Gas Station: ${event.gasStation}")

        Spacer(modifier = Modifier.height(16.dp))

        GoogleMap(
            modifier = Modifier.fillMaxWidth().height(250.dp),
            cameraPositionState = cameraPositionState
        ) {
            Marker(
                state = MarkerState(position = venueLocation),
                title = "Event Venue"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (event.posterUrl.isNotEmpty()) {
            Image(
                painter = rememberAsyncImagePainter(event.posterUrl),
                contentDescription = "Event Poster",
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { showPayment = true }) {
            Text("Buy Ticket")
        }

        if (showPayment) {
            PaymentScreen(eventId = event.id) { paymentInfo ->
                onPurchaseConfirmed(paymentInfo)
                showPayment = false
            }
        }
        MapScreen(
            venueLocation = LatLng(event.latitude, event.longitude),
            parkingLocation = LatLng(event.parkingLat, event.parkingLng),
            gasLocation = LatLng(event.gasLat, event.gasLng),
            onLocationSelected = { /* optional */ }
        )
    }
}