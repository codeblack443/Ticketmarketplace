package com.martin.ticketmarketplace.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.google.maps.android.compose.*

@Composable
fun MapScreen(
    venueLocation: LatLng? = null,
    parkingLocation: LatLng? = null,
    gasLocation: LatLng? = null,
    onLocationSelected: (LatLng) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val defaultLocation = venueLocation ?: LatLng(-1.2921, 36.8219)
    var selectedLocation by remember { mutableStateOf(defaultLocation) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(selectedLocation, 15f)
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val intent = result.data
            val place = Autocomplete.getPlaceFromIntent(intent!!)
            val latLng = LatLng(place.latLng!!.latitude, place.latLng!!.longitude)
            selectedLocation = latLng
            onLocationSelected(latLng)
        }
    }

    LaunchedEffect(Unit) {
        if (!Places.isInitialized()) {
            Places.initialize(context, "YOUR_API_KEY_HERE")
        }
    }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = {
            val uri = Uri.parse("google.navigation:q=${selectedLocation.latitude},${selectedLocation.longitude}")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            context.startActivity(intent)
        }) {
            Text("Navigate to Selected Location")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            val fields = listOf(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG)
            val intent = Autocomplete.IntentBuilder(AutocompleteActivityMode.FULLSCREEN, fields)
                .build(context)
            launcher.launch(intent)
        }) {
            Text("Search Address")
        }

        Spacer(modifier = Modifier.height(16.dp))

        GoogleMap(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            cameraPositionState = cameraPositionState
        ) {
            venueLocation?.let {
                Marker(state = MarkerState(position = it), title = "Event Venue")
            }
            parkingLocation?.let {
                Marker(state = MarkerState(position = it), title = "Parking")
            }
            gasLocation?.let {
                Marker(state = MarkerState(position = it), title = "Gas Station")
            }
        }
    }
}