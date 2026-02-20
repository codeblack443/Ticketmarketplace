package com.martin.ticketmarketplace.screens


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.martin.ticketmarketplace.data.Organizer
import com.martin.ticketmarketplace.viewmodel.OrganizerViewModel

@Composable
fun OrganizerScreen(viewModel: OrganizerViewModel) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var documentUrl by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Register Organizer", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })
        OutlinedTextField(value = documentUrl, onValueChange = { documentUrl = it }, label = { Text("Gov Auth Doc URL") })

        Button(
            onClick = {
                val organizer = Organizer(name = name, email = email, phone = phone, govAuthDocumentUrl = documentUrl)
                viewModel.addOrganizer(organizer)
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Submit")
        }
    }
}