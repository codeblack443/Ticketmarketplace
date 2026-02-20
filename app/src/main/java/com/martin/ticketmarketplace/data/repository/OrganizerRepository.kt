package com.martin.ticketmarketplace.data.repository



import com.martin.ticketmarketplace.data.dao.OrganizerDao
import com.martin.ticketmarketplace.data.Organizer

class OrganizerRepository(private val organizerDao: OrganizerDao) {
    suspend fun addOrganizer(organizer: Organizer) = organizerDao.insertOrganizer(organizer)
    suspend fun getOrganizer(id: Int) = organizerDao.getOrganizerById(id)
}