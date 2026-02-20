package com.martin.ticketmarketplace.data.dao



import androidx.room.*
import com.martin.ticketmarketplace.data.Organizer

@Dao
interface OrganizerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrganizer(organizer: Organizer)

    @Query("SELECT * FROM organizers WHERE id = :id")
    suspend fun getOrganizerById(id: Int): Organizer?
}