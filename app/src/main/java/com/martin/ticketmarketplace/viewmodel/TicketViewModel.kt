package com.martin.ticketmarketplace.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.martin.ticketmarketplace.data.Ticket
import com.martin.ticketmarketplace.data.dao.TicketDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.emptyFlow

class TicketViewModel(
    private val ticketDao: TicketDao,
    private val userId: Int
) : ViewModel() {

    val tickets: StateFlow<List<Ticket>> = ticketDao
        .getTicketsForUser(userId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    suspend fun addTicket(ticket: Ticket) {
        ticketDao.insertTicket(ticket)
        // No need to manually reload — Flow handles updates
    }
}