package com.martin.ticketmarketplace.data.repository


import com.martin.ticketmarketplace.data.dao.EventDao
import com.martin.ticketmarketplace.data.Event
import kotlinx.coroutines.flow.Flow

class EventRepository(private val eventDao: EventDao) {
    suspend fun addEvent(event: Event) = eventDao.insertEvent(event)
    fun getVerifiedEvents(): Flow<List<Event>> = eventDao.getVerifiedEvents()
    suspend fun verifyEvent(id: Int) = eventDao.markVerified(id)
}