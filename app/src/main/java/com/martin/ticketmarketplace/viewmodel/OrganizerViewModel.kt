package com.martin.ticketmarketplace.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.martin.ticketmarketplace.data.Organizer
import com.martin.ticketmarketplace.data.repository.OrganizerRepository
import kotlinx.coroutines.launch

class OrganizerViewModel(private val repository: OrganizerRepository) : ViewModel() {

    fun addOrganizer(organizer: Organizer) {
        viewModelScope.launch {
            repository.addOrganizer(organizer)
        }
    }
}