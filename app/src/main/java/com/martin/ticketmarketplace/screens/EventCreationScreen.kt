package com.martin.ticketmarketplace.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.LatLng
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.screens.MapScreen
import com.martin.ticketmarketplace.viewmodel.EventViewModel

@Composable
fun EventCreationScreen(
    viewModel: EventViewModel,
    organizerId: Int,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var venue by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var environment by remember { mutableStateOf("") }
    var parkingInfo by remember { mutableStateOf("") }
    var gasStation by remember { mutableStateOf("") }
    var mapUrl by remember { mutableStateOf("") }
    var posterUrl by remember { mutableStateOf("") }
    var videoUrl by remember { mutableStateOf("") }
    var latitude by remember { mutableStateOf(0.0) }
    var longitude by remember { mutableStateOf(0.0) }
    var showMap by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text("Create Event", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Event Name") })
        OutlinedTextField(value = venue, onValueChange = { venue = it }, label = { Text("Venue") })
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price") })
        OutlinedTextField(value = environment, onValueChange = { environment = it }, label = { Text("Environment") })
        OutlinedTextField(value = parkingInfo, onValueChange = { parkingInfo = it }, label = { Text("Parking Info") })
        OutlinedTextField(value = gasStation, onValueChange = { gasStation = it }, label = { Text("Nearest Gas Station") })
        OutlinedTextField(value = mapUrl, onValueChange = { mapUrl = it }, label = { Text("Map URL") })
        OutlinedTextField(value = posterUrl, onValueChange = { posterUrl = it }, label = { Text("Poster URL") })
        OutlinedTextField(value = videoUrl, onValueChange = { videoUrl = it }, label = { Text("Video URL") })

        Button(onClick = { showMap = true }, modifier = Modifier.padding(top = 8.dp)) {
            Text("Pick Location on Map")
        }

        if (showMap) {
            MapScreen(onLocationSelected = { latLng ->
                latitude = latLng.latitude
                longitude = latLng.longitude
                showMap = false
            })
        }

        Button(onClick = {
            val event = Event(
                name = name,
                venue = venue,
                dateStart = System.currentTimeMillis(),
                dateEnd = System.currentTimeMillis() + 3600000,
                price = price.toDoubleOrNull() ?: 0.0,
                environment = environment,
                parkingInfo = parkingInfo,
                gasStation = gasStation,
                mapUrl = mapUrl,
                posterUrl = posterUrl,
                videoUrl = videoUrl,
                organizerId = organizerId,
                latitude = latitude,
                longitude = longitude,
                parkingLat = latitude,
                parkingLng = longitude,
                gasLat = latitude,
                gasLng = longitude
            )
            viewModel.addEvent(event)
        }, modifier = Modifier.padding(top = 16.dp)) {
            Text("Submit Event")
        }
    }
}