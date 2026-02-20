package com.martin.ticketmarketplace.data.dao


import androidx.room.*
import com.martin.ticketmarketplace.data.Ticket
import kotlinx.coroutines.flow.Flow

@Dao
interface TicketDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTicket(ticket: Ticket)

    @Query("SELECT * FROM tickets WHERE userId = :userId")
    fun getTicketsForUser(userId: Int): Flow<List<Ticket>>
}