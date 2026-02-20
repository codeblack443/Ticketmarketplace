package com.martin.ticketmarketplace.data.repository



import com.martin.ticketmarketplace.data.dao.TicketDao
import com.martin.ticketmarketplace.data.Ticket
import kotlinx.coroutines.flow.Flow

class TicketRepository(private val ticketDao: TicketDao) {
    suspend fun addTicket(ticket: Ticket) = ticketDao.insertTicket(ticket)
    fun getTicketsForUser(userId: Int): Flow<List<Ticket>> = ticketDao.getTicketsForUser(userId)
}