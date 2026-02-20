package com.martin.ticketmarketplace.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.data.dao.EventDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch

class EventViewModel(private val eventDao: EventDao) : ViewModel() {

    val events: StateFlow<List<Event>> = eventDao
        .getAllEvents()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    suspend fun addEvent(event: Event) {
        eventDao.insertEvent(event)
        // No need to manually reload — Flow handles updates
    }
}