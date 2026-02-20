package com.martin.ticketmarketplace.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "organizers")
data class Organizer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val govAuthDocumentUrl: String
)